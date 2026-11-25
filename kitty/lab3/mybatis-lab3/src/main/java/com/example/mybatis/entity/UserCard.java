package com.example.mybatis.entity;

import lombok.Data;

/**
 * 用户身份信息实体类（lab3）
 * 与 User 通过 user_id 构成一对一关系：一个用户只有一张身份卡
 */
@Data
public class UserCard {

    private Integer id;

    /** 关联的用户 id */
    private Integer userId;

    /** 真实姓名 */
    private String realName;

    /** 身份证号 */
    private String idCardNo;
}
