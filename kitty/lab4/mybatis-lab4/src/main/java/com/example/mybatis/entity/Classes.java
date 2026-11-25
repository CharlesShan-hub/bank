package com.example.mybatis.entity;

import lombok.Data;

import java.util.List;

/**
 * 班级实体类（lab4）
 * 与 Student 构成一对多关系：一个班级包含多名学生
 */
@Data
public class Classes {

    private Integer id;

    /** 班级名称 */
    private String name;

    /** 年级 */
    private String grade;

    /** 一对多关联：班级下的所有学生 */
    private List<Student> students;
}
