package com.example.mybatis.entity;

import lombok.Data;

import java.util.List;

/**
 * 教师实体类（lab5）
 * 与 Student 构成多对多关系：一位老师可以带多名学生
 */
@Data
public class Teacher {

    private Integer id;

    private String name;

    /** 职称 */
    private String title;

    /** 教授科目 */
    private String subject;

    /** 多对多关联：老师名下的所有学生 */
    private List<Student> students;
}
