package com.demo.mybatis.entity;

import lombok.Data;

import java.math.BigDecimal;

/**
 * 账户实体（对应 mybatis_test 库的 account 表，lab2 使用）。
 * <p>金额字段采用 BigDecimal，避免浮点数精度丢失。</p>
 */
@Data
public class Account {

    /** 主键 */
    private Integer id;

    /** 账户归属的用户 id */
    private Integer userId;

    /** 银行卡号 */
    private String accountNo;

    /** 账户余额 */
    private BigDecimal balance;
}
