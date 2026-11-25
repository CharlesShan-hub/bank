package com.bank.server;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Spring Boot 启动类：整个后端的入口
 * 运行后监听 6995 端口（见 application.yml），前端 Vite 把 /api 代理到这里
 * 数据层：直接读写 MySQL，业务事务在 service/BankService
 */
@SpringBootApplication
public class BankApplication {

    public static void main(String[] args) {
        SpringApplication.run(BankApplication.class, args);
    }
}
