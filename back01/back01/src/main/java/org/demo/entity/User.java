package org.demo.entity;

import lombok.Data;

/**
 * 要求1：用户实体类
 * @Data 由 lombok 自动生成 getter/setter/toString 等属性相关方法
 */
@Data
public class User {
    /** 编号（主键自增） */
    private Integer id;
    /** 姓名 */
    private String name;
    /** 年龄 */
    private Integer age;
    /** 邮箱 */
    private String email;
}
