package com.bank.server.controller;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import com.bank.server.core.TimeFormat;
import com.bank.server.model.Account;
import com.bank.server.service.BankService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.tags.Tag;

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
@Tag(name = "账户管理", description = "管理端的账户列表、编辑与注销")
@RestController
@RequestMapping("/api/accounts")
public class AdminAccountController {

    private final BankService service;

    public AdminAccountController(BankService service) {
        this.service = service;
    }

    public record AccountUpdateBody(
            @Schema(description = "新余额，不能为负", example = "1000.00") BigDecimal balance,
            @Schema(description = "新状态，只能是 正常 或 注销", example = "正常") String status) {}

    /** 账户列表：手动拼装字段，联查所属用户名 */
    @Operation(summary = "账户列表", description = "返回所有账户并联查所属用户名")
    @GetMapping
    public List<Map<String, Object>> list() {
        List<Map<String, Object>> result = new ArrayList<>();
        for (Account account : service.listAccounts()) {
            String username = service.findUser(account.getUserId())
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

    /** 编辑账户：校验逻辑在业务层 */
    @Operation(summary = "编辑账户", description = "修改余额与状态，余额不能为负数")
    @PutMapping("/{id}")
    public Map<String, String> update(
            @Parameter(description = "账户 ID", example = "1") @PathVariable Long id,
            @RequestBody AccountUpdateBody body) {
        service.updateAccount(id, body.balance(), body.status());
        return Map.of("message", "修改成功");
    }

    /** 注销账户：软删除，只把状态置为「注销」，账户与用户信息均保留 */
    @Operation(summary = "注销账户", description = "软删除，仅把账户状态置为注销，数据保留")
    @PostMapping("/{id}/close")
    public Map<String, String> close(
            @Parameter(description = "账户 ID", example = "1") @PathVariable Long id) {
        service.closeAccount(id);
        return Map.of("message", "注销成功");
    }
}
