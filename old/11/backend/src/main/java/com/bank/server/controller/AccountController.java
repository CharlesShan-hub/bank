package com.bank.server.controller;

import java.math.BigDecimal;
import java.util.Map;

import com.bank.server.model.Account;
import com.bank.server.service.BankService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.tags.Tag;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 选做 2.3：普通用户主页后端（余额查询 / 存款 / 取款 / 转账）
 * 所有操作直接读写数据库，转账由业务层保证事务
 */
@Tag(name = "用户账户", description = "普通用户的余额查询与资金操作")
@RestController
@RequestMapping("/api")
public class AccountController {

    private final BankService service;

    public AccountController(BankService service) {
        this.service = service;
    }

    public record AmountBody(
            @Schema(description = "金额，必须大于 0", example = "100.00") BigDecimal amount) {}

    public record TransferBody(
            @Schema(description = "收款账号", example = "6228000002") String toAccountNo,
            @Schema(description = "转账金额，必须大于 0", example = "50.00") BigDecimal amount) {}

    /** 2.3：当前用户账户信息（账号 + 实时余额） */
    @Operation(summary = "查询账户", description = "按用户 ID 查询账号、余额与状态")
    @GetMapping("/account/{userId}")
    public Map<String, Object> mine(
            @Parameter(description = "用户 ID", example = "2") @PathVariable Long userId) {
        Account account = service.getAccountByUserId(userId);
        return Map.of(
                "id", account.getId(),
                "accountNo", account.getAccountNo(),
                "balance", account.getBalance(),
                "status", account.getStatus());
    }

    /** 2.3：存款 */
    @Operation(summary = "存款", description = "余额累加，账户注销时不允许操作")
    @PostMapping("/account/{userId}/deposit")
    public Map<String, String> deposit(
            @Parameter(description = "用户 ID", example = "2") @PathVariable Long userId,
            @RequestBody AmountBody body) {
        checkAmount(body.amount());
        service.deposit(userId, body.amount());
        return Map.of("message", "存款成功");
    }

    /** 2.3：取款 */
    @Operation(summary = "取款", description = "余额不足时返回 400")
    @PostMapping("/account/{userId}/withdraw")
    public Map<String, String> withdraw(
            @Parameter(description = "用户 ID", example = "2") @PathVariable Long userId,
            @RequestBody AmountBody body) {
        checkAmount(body.amount());
        service.withdraw(userId, body.amount());
        return Map.of("message", "取款成功");
    }

    /** 2.3：转账（扣款与入账在同一事务内完成） */
    @Operation(summary = "转账", description = "按收款账号转账，扣款与入账在同一事务内完成")
    @PostMapping("/account/{userId}/transfer")
    public Map<String, String> transfer(
            @Parameter(description = "转出用户 ID", example = "2") @PathVariable Long userId,
            @RequestBody TransferBody body) {
        checkAmount(body.amount());
        service.transfer(userId, body.toAccountNo(), body.amount());
        return Map.of("message", "转账成功");
    }

    /** 金额校验：非空且 > 0（signum() <= 0 覆盖 0 和负数） */
    private void checkAmount(BigDecimal amount) {
        if (amount == null || amount.signum() <= 0) {
            throw new IllegalArgumentException("金额必须大于 0");
        }
    }
}
