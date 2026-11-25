package com.bank.server.service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import com.bank.server.core.BankRepository;
import com.bank.server.model.Account;
import com.bank.server.model.User;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 业务层：执行业务规则，为需要原子性的复合操作提供事务边界
 */
@Service
public class BankService {

    private final BankRepository repository;

    public BankService(BankRepository repository) {
        this.repository = repository;
    }

    /* ====== 用户 ====== */

    public List<User> listUsers() {
        return repository.findAllUsers();
    }

    public Optional<User> findUser(Long id) {
        return repository.findUser(id);
    }

    public User getUser(Long id) {
        return repository.findUser(id)
                .orElseThrow(() -> new IllegalArgumentException("用户不存在"));
    }

    /** 编辑用户：用户名改动时查重（排除自己）；密码为空则不改 */
    public void updateUser(Long id, String username, String password) {
        User user = getUser(id);
        if (username != null && !username.isBlank()) {
            repository.findUserByUsername(username)
                    .filter(other -> !other.getId().equals(id))
                    .ifPresent(other -> {
                        throw new IllegalArgumentException("用户名已存在");
                    });
            user.setUsername(username);
        }
        if (password != null && !password.isBlank()) {
            user.setPassword(password);
        }
        repository.updateUser(user);
    }

    /** 删除用户：admin 保护；名下账户由外键级联删除 */
    public void deleteUser(Long id) {
        User user = getUser(id);
        if ("admin".equals(user.getUsername())) {
            throw new IllegalArgumentException("不允许删除管理员");
        }
        repository.deleteUser(id);
    }

    /* ====== 账户 ====== */

    public List<Account> listAccounts() {
        return repository.findAllAccounts();
    }

    public Account getAccount(Long id) {
        return repository.findAccount(id)
                .orElseThrow(() -> new IllegalArgumentException("账户不存在"));
    }

    public Account getAccountByUserId(Long userId) {
        return repository.findAccountByUserId(userId)
                .orElseThrow(() -> new IllegalArgumentException("账户不存在"));
    }

    /** 编辑账户：余额不能为负，状态只允许 正常 / 注销 */
    public void updateAccount(Long id, BigDecimal balance, String status) {
        Account account = getAccount(id);
        if (balance != null) {
            if (balance.signum() < 0) {
                throw new IllegalArgumentException("余额不能为负数");
            }
            account.setBalance(balance);
        }
        if (status != null && !status.isBlank()) {
            if (!"正常".equals(status) && !"注销".equals(status)) {
                throw new IllegalArgumentException("账户状态非法");
            }
            account.setStatus(status);
        }
        repository.updateAccount(account);
    }

    /** 注销账户：软删除，只把状态置为「注销」 */
    public void closeAccount(Long id) {
        Account account = getAccount(id);
        account.setStatus("注销");
        repository.updateAccount(account);
    }

    /* ====== 认证 ====== */

    /** 登录：查不到用户与密码错误报同一句话，避免暴露用户名是否存在 */
    public User login(String username, String password) {
        User user = repository.findUserByUsername(username)
                .orElseThrow(() -> new IllegalArgumentException("用户名或密码错误"));
        if (!user.getPassword().equals(password)) {
            throw new IllegalArgumentException("用户名或密码错误");
        }
        return user;
    }

    /** 注册：查重 → 建用户 → 自动开户，同一事务内完成 */
    @Transactional
    public User register(String username, String password) {
        if (repository.findUserByUsername(username).isPresent()) {
            throw new IllegalArgumentException("用户名已存在");
        }
        User user = new User();
        user.setUsername(username);
        user.setPassword(password);
        user.setRole("user");
        long userId = repository.insertUser(user);
        user.setId(userId);

        Account account = new Account();
        account.setUserId(userId);
        account.setAccountNo("6228" + String.format("%06d", userId));
        account.setBalance(BigDecimal.ZERO);
        repository.insertAccount(account);
        return user;
    }

    /* ====== 金额操作 ====== */

    @Transactional
    public void deposit(Long userId, BigDecimal amount) {
        Account account = requireActiveAccount(userId);
        repository.addBalance(account.getId(), amount);
    }

    @Transactional
    public void withdraw(Long userId, BigDecimal amount) {
        Account account = requireActiveAccount(userId);
        if (repository.deductBalance(account.getId(), amount) == 0) {
            throw new IllegalArgumentException("余额不足");
        }
    }

    /** 转账：扣款与入账在同一事务内，任一步失败整体回滚 */
    @Transactional
    public void transfer(Long userId, String toAccountNo, BigDecimal amount) {
        Account from = requireActiveAccount(userId);
        Account to = repository.findAccountByAccountNo(toAccountNo)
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
    }

    /** 取账户并要求状态正常，已注销的账户不允许存取转 */
    private Account requireActiveAccount(Long userId) {
        Account account = getAccountByUserId(userId);
        if (!"正常".equals(account.getStatus())) {
            throw new IllegalArgumentException("账户已注销，无法操作");
        }
        return account;
    }
}
