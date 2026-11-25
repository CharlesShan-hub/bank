package com.demo.mybatis.entity;

import lombok.Data;

/**
 * 学生实体（对应 mybatis_test 库的 student 表，lab4 使用）。
 * <p>多对一方：通过 classes 属性指向学生所在的班级。</p>
 */
@Data
public class Student {

    /** 主键 */
    private Integer id;

    /** 学生姓名 */
    private String name;

    /** 年龄 */
    private Integer age;

    /** 外键：班级 id */
    private Integer classesId;

    /** 多对一属性：所属班级对象 */
    private Classes classes;
}
