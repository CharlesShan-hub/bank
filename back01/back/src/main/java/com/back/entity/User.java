package com.back.entity;

import lombok.Data;

/**
 * 要求1：用户实体类
 * @Data 由 lombok 自动生成 getter/setter/toString 等属性相关方法
 */
@Data
public class User {
    /** 用户编号（主键自增） */
    private Integer id;
    /** 用户名 */
    private String username;
    /** 密码 */
    private String password;
    /** 手机号 */
    private String phone;
}
