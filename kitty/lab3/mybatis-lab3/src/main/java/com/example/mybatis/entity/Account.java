package com.example.mybatis.entity;

import lombok.Data;

import java.math.BigDecimal;

/**
 * 账户实体类（lab2 银行系统账户表）
 */
@Data
public class Account {

    private Integer id;

    /** 所属用户 id */
    private Integer userId;

    /** 银行卡号 */
    private String accountNo;

    /** 余额 */
    private BigDecimal balance;
}
