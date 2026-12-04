package com.example.mybatis.entity;

import lombok.Data;

import java.util.List;

/**
 * 学生实体类（lab5）
 * 与 Teacher 构成多对多关系：一名学生可以有多位老师
 */
@Data
public class Student {

    private Integer id;

    private String name;

    private Integer age;

    /** 外键：所属班级 id（沿用实验四学生表结构） */
    private Integer classesId;

    /** 多对多关联：学生的所有老师 */
    private List<Teacher> teachers;
}
