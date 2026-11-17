package com.bank.entity;

import lombok.Data;

/**
 * 要求1：账户实体类
 * @Data 由 lombok 自动生成 getter/setter/toString 等属性相关方法
 */
@Data
public class Account {
    /** 账户编号（主键自增） */
    private Integer id;
    /** 所属用户的 id */
    private Integer userId;
    /** 账户余额 */
    private Double balance;
}
