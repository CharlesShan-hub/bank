package com.demo.mybatis.entity;

import lombok.Data;

/**
 * 用户身份卡实体（对应 mybatis_test 库的 user_card 表，lab3 使用）。
 * <p>通过 user_id 与 user 表一对一关联：每位用户名下仅登记一张身份卡。</p>
 */
@Data
public class UserCard {

    /** 主键 */
    private Integer id;

    /** 外键：所属用户 id */
    private Integer userId;

    /** 真实姓名 */
    private String realName;

    /** 身份证号码 */
    private String idCardNo;
}
