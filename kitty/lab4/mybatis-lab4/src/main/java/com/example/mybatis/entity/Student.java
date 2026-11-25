package com.example.mybatis.entity;

import lombok.Data;

/**
 * 学生实体类（lab4）
 * 与 Classes 构成多对一关系：每名学生属于一个班级
 */
@Data
public class Student {

    private Integer id;

    private String name;

    private Integer age;

    /** 外键：所属班级 id */
    private Integer classesId;

    /** 多对一关联：学生所属班级 */
    private Classes classes;
}
