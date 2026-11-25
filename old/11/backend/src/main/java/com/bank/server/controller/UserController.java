package com.bank.server.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import com.bank.server.core.TimeFormat;
import com.bank.server.model.User;
import com.bank.server.service.BankService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.tags.Tag;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 选做 2.1：用户管理
 * - GET    /api/users      用户列表
 * - PUT    /api/users/{id} 编辑（用户名查重；密码留空表示不改）
 * - DELETE /api/users/{id} 删除（admin 保护；级联删除名下账户）
 */
@Tag(name = "用户管理", description = "管理端的用户增删改查")
@RestController
@RequestMapping("/api/users")
public class UserController {

    private final BankService service;

    public UserController(BankService service) {
        this.service = service;
    }

    public record UserUpdateBody(
            @Schema(description = "新用户名，留空表示不修改", example = "zhangsan") String username,
            @Schema(description = "新密码，留空表示不修改", example = "123456") String password) {}

    /** 用户列表：手动挑字段返回，不把 password 带出去 */
    @Operation(summary = "用户列表", description = "返回所有用户，不包含密码")
    @GetMapping
    public List<Map<String, Object>> list() {
        List<Map<String, Object>> result = new ArrayList<>();
        for (User u : service.listUsers()) {
            result.add(Map.of(
                    "id", u.getId(),
                    "username", u.getUsername(),
                    "role", u.getRole(),
                    "createdAt", TimeFormat.of(u.getCreatedAt())));
        }
        return result;
    }

    /** 编辑用户：用户名查重与密码留空处理都在业务层 */
    @Operation(summary = "编辑用户", description = "用户名改动时查重，密码留空表示不修改")
    @PutMapping("/{id}")
    public Map<String, String> update(
            @Parameter(description = "用户 ID", example = "2") @PathVariable Long id,
            @RequestBody UserUpdateBody body) {
        service.updateUser(id, body.username(), body.password());
        return Map.of("message", "修改成功");
    }

    /** 删除用户：admin 保护；名下账户由数据库外键级联删除 */
    @Operation(summary = "删除用户", description = "admin 账号受保护，删除时级联清理名下账户")
    @DeleteMapping("/{id}")
    public Map<String, String> delete(
            @Parameter(description = "用户 ID", example = "2") @PathVariable Long id) {
        service.deleteUser(id);
        return Map.of("message", "删除成功");
    }
}
