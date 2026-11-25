package com.bank.server.core;

import java.math.BigDecimal;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.List;
import java.util.Optional;

import com.bank.server.model.Account;
import com.bank.server.model.User;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Component;

/**
 * 数据库访问层：只负责 SQL 与行映射，业务规则与事务在 service/BankService
 * 表结构见 resources/schema.sql
 */
@Component
public class BankRepository {

    private static final RowMapper<User> USER_MAPPER = (rs, rowNum) -> {
        User user = new User();
        user.setId(rs.getLong("id"));
        user.setUsername(rs.getString("username"));
        user.setPassword(rs.getString("password"));
        user.setRole(rs.getString("role"));
        user.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
        return user;
    };

    private static final RowMapper<Account> ACCOUNT_MAPPER = (rs, rowNum) -> {
        Account account = new Account();
        account.setId(rs.getLong("id"));
        account.setUserId(rs.getLong("user_id"));
        account.setAccountNo(rs.getString("account_no"));
        account.setBalance(rs.getBigDecimal("balance"));
        account.setStatus(rs.getString("status"));
        account.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
        return account;
    };

    private final JdbcTemplate jdbc;

    public BankRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    /* ====== 用户 ====== */

    public List<User> findAllUsers() {
        return jdbc.query("SELECT id, username, password, role, created_at FROM bank_user", USER_MAPPER);
    }

    public Optional<User> findUser(Long id) {
        return jdbc.query("SELECT id, username, password, role, created_at FROM bank_user WHERE id = ?",
                USER_MAPPER, id).stream().findFirst();
    }

    public Optional<User> findUserByUsername(String username) {
        return jdbc.query("SELECT id, username, password, role, created_at FROM bank_user WHERE username = ?",
                USER_MAPPER, username).stream().findFirst();
    }

    public long countUsers() {
        return jdbc.queryForObject("SELECT COUNT(*) FROM bank_user", Long.class);
    }

    /** 插入用户并回填数据库生成的自增主键 */
    public long insertUser(User user) {
        KeyHolder keyHolder = new GeneratedKeyHolder();
        jdbc.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(
                    "INSERT INTO bank_user (username, password, role, created_at) VALUES (?, ?, ?, ?)",
                    Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, user.getUsername());
            ps.setString(2, user.getPassword());
            ps.setString(3, user.getRole());
            ps.setTimestamp(4, Timestamp.valueOf(user.getCreatedAt()));
            return ps;
        }, keyHolder);
        return keyHolder.getKey().longValue();
    }

    public void updateUser(User user) {
        jdbc.update("UPDATE bank_user SET username = ?, password = ?, role = ? WHERE id = ?",
                user.getUsername(), user.getPassword(), user.getRole(), user.getId());
    }

    /** 删除用户；名下账户由外键 ON DELETE CASCADE 一并删除 */
    public void deleteUser(Long id) {
        jdbc.update("DELETE FROM bank_user WHERE id = ?", id);
    }

    /* ====== 账户 ====== */

    public List<Account> findAllAccounts() {
        return jdbc.query("SELECT id, user_id, account_no, balance, status, created_at FROM bank_account",
                ACCOUNT_MAPPER);
    }

    public Optional<Account> findAccount(Long id) {
        return jdbc.query(
                "SELECT id, user_id, account_no, balance, status, created_at FROM bank_account WHERE id = ?",
                ACCOUNT_MAPPER, id).stream().findFirst();
    }

    public Optional<Account> findAccountByUserId(Long userId) {
        return jdbc.query(
                "SELECT id, user_id, account_no, balance, status, created_at FROM bank_account WHERE user_id = ?",
                ACCOUNT_MAPPER, userId).stream().findFirst();
    }

    public Optional<Account> findAccountByAccountNo(String accountNo) {
        return jdbc.query(
                "SELECT id, user_id, account_no, balance, status, created_at FROM bank_account WHERE account_no = ?",
                ACCOUNT_MAPPER, accountNo).stream().findFirst();
    }

    /** 插入账户并回填数据库生成的自增主键 */
    public long insertAccount(Account account) {
        KeyHolder keyHolder = new GeneratedKeyHolder();
        jdbc.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(
                    "INSERT INTO bank_account (user_id, account_no, balance, status, created_at) "
                            + "VALUES (?, ?, ?, ?, ?)",
                    Statement.RETURN_GENERATED_KEYS);
            ps.setLong(1, account.getUserId());
            ps.setString(2, account.getAccountNo());
            ps.setBigDecimal(3, account.getBalance());
            ps.setString(4, account.getStatus());
            ps.setTimestamp(5, Timestamp.valueOf(account.getCreatedAt()));
            return ps;
        }, keyHolder);
        return keyHolder.getKey().longValue();
    }

    public void updateAccount(Account account) {
        jdbc.update("UPDATE bank_account SET user_id = ?, account_no = ?, balance = ?, status = ? WHERE id = ?",
                account.getUserId(), account.getAccountNo(), account.getBalance(), account.getStatus(),
                account.getId());
    }

    /* ====== 余额操作 ====== */

    /** 条件扣款：余额足够才扣，返回受影响行数，0 表示余额不足 */
    public int deductBalance(Long accountId, BigDecimal amount) {
        return jdbc.update("UPDATE bank_account SET balance = balance - ? WHERE id = ? AND balance >= ?",
                amount, accountId, amount);
    }

    /** 加款 */
    public void addBalance(Long accountId, BigDecimal amount) {
        jdbc.update("UPDATE bank_account SET balance = balance + ? WHERE id = ?", amount, accountId);
    }
}
