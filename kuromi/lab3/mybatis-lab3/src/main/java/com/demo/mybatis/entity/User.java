package com.demo.mybatis.entity;

import lombok.Data;

/**
 * 用户实体（对应 mybatis_test 库的 user 表）。
 * <p>lab1 中用于增删改查练习；lab3 在此基础上扩展 userCard 属性，
 * 承载与 user_card 表一对一关联的查询结果。</p>
 */
@Data
public class User {

    /** 主键 */
    private Integer id;

    /** 登录名 */
    private String username;

    /** 密码 */
    private String password;

    /** 角色：admin / user */
    private String role;

    /** 一对一属性：该用户的身份信息（lab3 加入） */
    private UserCard userCard;
}
