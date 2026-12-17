package com.lab.entity;

import lombok.Data;

/**
 * 用户实体（管理员 / 社团成员），多对一关联 club
 */
@Data
public class User {

    /** 主键，自增 */
    private Integer id;
    /** 登录账号（唯一） */
    private String username;
    /** 登录密码 */
    private String password;
    /** 真实姓名（页面显示用） */
    private String realName;
    /** admin = 管理员，student = 普通成员 */
    private String role;
    /** 所属社团 id，管理员为 null */
    private Integer clubId;
}
