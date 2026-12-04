package com.demo.mybatis.entity;

import lombok.Data;

import java.util.List;

/**
 * 学生实体（对应 mybatis_test 库的 student 表，实验五使用）。
 * <p>多对多关系：通过 teachers 集合持有该学生选修的全部教师。</p>
 */
@Data
public class Student {

    /** 主键 */
    private Integer id;

    /** 学生姓名 */
    private String name;

    /** 年龄 */
    private Integer age;

    /** 外键：班级 id（沿用实验四学生表结构） */
    private Integer classesId;

    /** 多对多属性：学生对应的教师列表 */
    private List<Teacher> teachers;
}
