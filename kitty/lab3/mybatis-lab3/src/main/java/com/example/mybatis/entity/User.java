package com.example.mybatis.entity;

import lombok.Data;

/**
 * 用户实体类（lab1 银行系统用户表）
 * lab3 补充：增加 userCard 属性承载一对一关联的身份信息
 */
@Data
public class User {

    private Integer id;

    private String username;

    private String password;

    private String role;

    /** 一对一关联：用户对应的身份信息（lab3） */
    private UserCard userCard;
}
