package com.bank.server.controller;

import java.util.Map;

import com.bank.server.model.User;
import com.bank.server.service.BankService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.tags.Tag;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 必做要求：注册 + 登录
 * - POST /api/register：用户名查重后建用户，并自动开立一个账户
 * - POST /api/login：校验密码，返回 { id, username, role } 供前端按角色分流
 */
@Tag(name = "认证", description = "注册与登录")
@RestController
@RequestMapping("/api")
public class AuthController {

    private final BankService service;

    public AuthController(BankService service) {
        this.service = service;
    }

    // 请求体用 record 定义：不可变、自动生成访问器，Java 17 的简洁写法
    public record RegisterBody(
            @Schema(description = "用户名", example = "zhangsan") String username,
            @Schema(description = "密码", example = "123456") String password) {}

    public record LoginBody(
            @Schema(description = "用户名", example = "admin") String username,
            @Schema(description = "密码", example = "123456") String password) {}

    /** 注册：非空校验 → 建用户并自动开户 */
    @Operation(summary = "注册", description = "用户名查重后创建用户，并自动开立一个账户")
    @PostMapping("/register")
    public Map<String, String> register(@RequestBody RegisterBody body) {
        // 参数非法直接抛异常，由 GlobalExceptionHandler 统一转成 400 + message
        if (body.username() == null || body.username().isBlank()
                || body.password() == null || body.password().isBlank()) {
            throw new IllegalArgumentException("用户名和密码不能为空");
        }
        service.register(body.username(), body.password());
        return Map.of("message", "注册成功");
    }

    /** 登录：返回用户信息（不返回密码） */
    @Operation(summary = "登录", description = "校验用户名与密码，返回用户 ID、用户名与角色")
    @PostMapping("/login")
    public Map<String, Object> login(@RequestBody LoginBody body) {
        User user = service.login(body.username(), body.password());
        return Map.of("id", user.getId(), "username", user.getUsername(), "role", user.getRole());
    }
}
