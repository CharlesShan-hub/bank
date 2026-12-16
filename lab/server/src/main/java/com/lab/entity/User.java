package com.lab.entity;

import lombok.Data;

/**
 * 用户实体（管理员 / 社团成员），多对一关联 club
 */
@Data
public class User {

    private Integer id;
    private String username;
    private String password;
    private String realName;
    /** admin = 管理员，student = 普通成员 */
    private String role;
    /** 所属社团 id，管理员为 null */
    private Integer clubId;
}
