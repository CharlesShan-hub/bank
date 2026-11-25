package com.bank.server.controller;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import com.bank.server.core.BankStore;
import com.bank.server.core.TimeFormat;
import com.bank.server.model.Account;
import com.bank.server.model.User;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 选做 2.2：管理端账户管理
 * - GET  /api/accounts             账户列表（联查用户名）
 * - PUT  /api/accounts/{id}        编辑余额与状态
 * - POST /api/accounts/{id}/close  注销账户（软删除）
 */
@RestController
@RequestMapping("/api/accounts")
public class AdminAccountController {

    private final BankStore store;

    public AdminAccountController(BankStore store) {
        this.store = store;
    }

    public record AccountUpdateBody(BigDecimal balance, String status) {}

    /** 账户列表：手动拼装字段，联查所属用户名 */
    @GetMapping
    public List<Map<String, Object>> list() {
        List<Map<String, Object>> result = new ArrayList<>();
        for (Account account : store.allAccounts()) {
            String username = store.findUser(account.getUserId())
                    .map(u -> u.getUsername())
                    .orElse("-");
            result.add(Map.of(
                    "id", account.getId(),
                    "userId", account.getUserId(),
                    "username", username,
                    "accountNo", account.getAccountNo(),
                    "balance", account.getBalance(),
                    "status", account.getStatus(),
                    "createdAt", TimeFormat.of(account.getCreatedAt())));
        }
        return result;
    }

    /** 编辑账户：余额不能为负，状态只允许 正常 / 注销 */
    @PutMapping("/{id}")
    public Map<String, String> update(@PathVariable Long id, @RequestBody AccountUpdateBody body) {
        Account account = store.findAccount(id)
                .orElseThrow(() -> new IllegalArgumentException("账户不存在"));
        if (body.balance() != null) {
            if (body.balance().signum() < 0) {
                throw new IllegalArgumentException("余额不能为负数");
            }
            account.setBalance(body.balance());
        }
        if (body.status() != null && !body.status().isBlank()) {
            if (!"正常".equals(body.status()) && !"注销".equals(body.status())) {
                throw new IllegalArgumentException("账户状态非法");
            }
            account.setStatus(body.status());
        }
        store.saveAccount(account);
        return Map.of("message", "修改成功");
    }

    /** 注销账户：软删除，只把状态置为「注销」，账户与用户信息均保留 */
    @PostMapping("/{id}/close")
    public Map<String, String> close(@PathVariable Long id) {
        Account account = store.findAccount(id)
                .orElseThrow(() -> new IllegalArgumentException("账户不存在"));
        account.setStatus("注销");
        store.saveAccount(account);
        return Map.of("message", "注销成功");
    }
}
