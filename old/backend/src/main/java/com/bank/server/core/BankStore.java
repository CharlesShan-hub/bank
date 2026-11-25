package com.bank.server.core;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.Comparator;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

import com.bank.server.model.Account;
import com.bank.server.model.User;

import org.springframework.dao.DuplicateKeyException;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.support.TransactionSynchronization;
import org.springframework.transaction.support.TransactionSynchronizationManager;

/**
 * 缓存层与事务入口
 * 读：全部走内存缓存；写：先落库，事务提交后再刷新缓存，数据库始终是权威
 * 缓存启动时由 DataSeeder 调用 warmUp() 从数据库全量加载，运行期不做过期淘汰
 */
@Component
public class BankStore {

    private final BankRepository repository;

    private final Map<Long, User> users = new ConcurrentHashMap<>();
    private final Map<Long, Account> accounts = new ConcurrentHashMap<>();

    public BankStore(BankRepository repository) {
        this.repository = repository;
    }

    /* ====== 缓存预热 ====== */

    /** 从数据库全量加载到缓存；仅在启动时调用 */
    public void warmUp() {
        users.clear();
        accounts.clear();
        repository.findAllUsers().forEach(user -> users.put(user.getId(), user));
        repository.findAllAccounts().forEach(account -> accounts.put(account.getId(), account));
    }

    /* ====== 用户 ====== */

    /** 新增或更新用户；先落库，提交后再写缓存 */
    public User saveUser(User user) {
        if (user.getId() == null) {
            user.setId(repository.insertUser(user));
        } else {
            repository.updateUser(user);
        }
        Long id = user.getId();
        afterCommit(() -> users.put(id, user));
        return user;
    }

    public Optional<User> findUser(Long id) {
        return Optional.ofNullable(users.get(id));
    }

    /** 按用户名精确查找 */
    public Optional<User> findUserByUsername(String username) {
        return users.values().stream()
                .filter(u -> u.getUsername().equals(username))
                .findFirst();
    }

    public boolean existsByUsername(String username) {
        return findUserByUsername(username).isPresent();
    }

    /** 全部用户，按 id 升序（与数据库自增主键的自然顺序一致） */
    public Collection<User> allUsers() {
        return users.values().stream()
                .sorted(Comparator.comparing(User::getId))
                .toList();
    }

    public long userCount() {
        return users.size();
    }

    /** 删除用户；数据库外键级联删除账户，缓存同步清理 */
    public void deleteUser(Long id) {
        repository.deleteUser(id);
        afterCommit(() -> {
            users.remove(id);
            accounts.entrySet().removeIf(entry -> entry.getValue().getUserId().equals(id));
        });
    }

    /* ====== 账户 ====== */

    /** 新增或更新账户；先落库，提交后再写缓存 */
    public Account saveAccount(Account account) {
        if (account.getId() == null) {
            account.setId(repository.insertAccount(account));
        } else {
            repository.updateAccount(account);
        }
        Long id = account.getId();
        afterCommit(() -> accounts.put(id, account));
        return account;
    }

    /** 按所属用户找账户（本系统一个用户只有一个账户） */
    public Optional<Account> findAccountByUserId(Long userId) {
        return accounts.values().stream()
                .filter(a -> a.getUserId().equals(userId))
                .findFirst();
    }

    /** 按账号找账户（转账时定位收款方） */
    public Optional<Account> findAccountByAccountNo(String accountNo) {
        return accounts.values().stream()
                .filter(a -> a.getAccountNo().equals(accountNo))
                .findFirst();
    }

    public Optional<Account> findAccount(Long id) {
        return Optional.ofNullable(accounts.get(id));
    }

    /** 全部账户，按 id 升序（管理端账户列表用） */
    public Collection<Account> allAccounts() {
        return accounts.values().stream()
                .sorted(Comparator.comparing(Account::getId))
                .toList();
    }

    /* ====== 事务级业务操作 ====== */

    /** 注册：同一事务内建用户并自动开户，避免出现没有账户的孤儿用户 */
    @Transactional
    public User register(String username, String password) {
        if (existsByUsername(username)) {
            throw new IllegalArgumentException("用户名已存在");
        }
        User user = new User();
        user.setUsername(username);
        user.setPassword(password);
        user.setRole("user");
        try {
            saveUser(user);
        } catch (DuplicateKeyException e) {
            // 并发注册时应用层查重可能漏掉，由唯一索引兜底
            throw new IllegalArgumentException("用户名已存在");
        }

        Account account = new Account();
        account.setUserId(user.getId());
        account.setAccountNo("6228" + String.format("%06d", user.getId()));
        account.setBalance(BigDecimal.ZERO);
        saveAccount(account);
        return user;
    }

    /** 存款：余额直接累加 */
    @Transactional
    public void deposit(Long userId, BigDecimal amount) {
        Account account = requireActiveAccount(userId);
        repository.addBalance(account.getId(), amount);
        afterCommit(() -> refreshAccount(account.getId()));
    }

    /** 取款：条件扣款，受影响行数为 0 即余额不足 */
    @Transactional
    public void withdraw(Long userId, BigDecimal amount) {
        Account account = requireActiveAccount(userId);
        if (repository.deductBalance(account.getId(), amount) == 0) {
            throw new IllegalArgumentException("余额不足");
        }
        afterCommit(() -> refreshAccount(account.getId()));
    }

    /** 转账：扣款与入账在同一事务内，任一步失败整体回滚 */
    @Transactional
    public void transfer(Long userId, String toAccountNo, BigDecimal amount) {
        Account from = requireActiveAccount(userId);
        Account to = findAccountByAccountNo(toAccountNo)
                .orElseThrow(() -> new IllegalArgumentException("目标账户不存在"));
        if (to.getId().equals(from.getId())) {
            throw new IllegalArgumentException("不能转账给自己");
        }
        if (!"正常".equals(to.getStatus())) {
            throw new IllegalArgumentException("目标账户已注销，无法收款");
        }
        if (repository.deductBalance(from.getId(), amount) == 0) {
            throw new IllegalArgumentException("余额不足");
        }
        repository.addBalance(to.getId(), amount);
        afterCommit(() -> {
            refreshAccount(from.getId());
            refreshAccount(to.getId());
        });
    }

    /* ====== 内部工具 ====== */

    private Account requireAccount(Long userId) {
        return findAccountByUserId(userId)
                .orElseThrow(() -> new IllegalArgumentException("账户不存在"));
    }

    /** 取账户并要求状态正常，已注销的账户不允许存取转 */
    private Account requireActiveAccount(Long userId) {
        Account account = requireAccount(userId);
        if (!"正常".equals(account.getStatus())) {
            throw new IllegalArgumentException("账户已注销，无法操作");
        }
        return account;
    }

    /** 事务提交后从数据库回读最新余额到缓存 */
    private void refreshAccount(Long accountId) {
        repository.findAccount(accountId).ifPresent(account -> accounts.put(account.getId(), account));
    }

    /** 有事务时挂到提交后执行，无事务时立即执行，避免回滚后缓存残留脏数据 */
    private void afterCommit(Runnable action) {
        if (!TransactionSynchronizationManager.isSynchronizationActive()) {
            action.run();
            return;
        }
        TransactionSynchronizationManager.registerSynchronization(new TransactionSynchronization() {
            @Override
            public void afterCommit() {
                action.run();
            }
        });
    }
}
