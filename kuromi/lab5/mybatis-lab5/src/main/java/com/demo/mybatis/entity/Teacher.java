package com.demo.mybatis.entity;

import lombok.Data;

import java.util.List;

/**
 * 教师实体（对应 mybatis_test 库的 teacher 表，实验五使用）。
 * <p>多对多关系：通过 students 集合持有该教师名下的全部学生。</p>
 */
@Data
public class Teacher {

    /** 主键 */
    private Integer id;

    /** 教师姓名 */
    private String name;

    /** 职称 */
    private String title;

    /** 教授科目 */
    private String subject;

    /** 多对多属性：教师名下的学生列表 */
    private List<Student> students;
}
