package com.bank.server.config;

import java.math.BigDecimal;

import com.bank.server.core.BankStore;
import com.bank.server.model.Account;
import com.bank.server.model.User;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

/**
 * 启动时预热缓存，并在数据库为空时预置演示数据
 * 已有数据则直接跳过，保证重启后数据不会被重置
 */
@Component
public class DataSeeder implements CommandLineRunner {

    private final BankStore store;

    public DataSeeder(BankStore store) {
        this.store = store;
    }

    @Override
    public void run(String... args) {
        // 先把数据库里的数据全量装入缓存，再判断是否需要预置
        store.warmUp();
        if (store.userCount() > 0) {
            System.out.println("数据库已有用户数据，跳过演示数据预置");
            return;
        }

        User admin = saveUser("admin", "123456", "admin");
        User zhangsan = saveUser("zhangsan", "123456", "user");
        User lisi = saveUser("lisi", "123456", "user");
        User wangwu = saveUser("wangwu", "123456", "user");

        // 给三个普通用户各开一个账户并预置余额
        saveAccount(zhangsan, new BigDecimal("5200.00"));
        saveAccount(lisi, new BigDecimal("7800.25"));
        saveAccount(wangwu, new BigDecimal("320.50"));

        System.out.println("已预置演示数据：管理员 " + admin.getUsername() + " + 3 个普通用户及其账户");
    }

    /** 新增一个用户（演示数据，密码明文仅为课程作业简化） */
    private User saveUser(String username, String password, String role) {
        User user = new User();
        user.setUsername(username);
        user.setPassword(password);
        user.setRole(role);
        return store.saveUser(user);
    }

    /** 给用户开户：账号规则 = 6228 + 用户ID 六位补零（与注册自动开户一致） */
    private void saveAccount(User user, BigDecimal balance) {
        Account account = new Account();
        account.setUserId(user.getId());
        account.setAccountNo("6228" + String.format("%06d", user.getId()));
        account.setBalance(balance);
        store.saveAccount(account);
    }
}
