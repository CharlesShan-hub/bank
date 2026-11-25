package com.demo.mybatis.entity;

import lombok.Data;

import java.util.List;

/**
 * 班级实体（对应 mybatis_test 库的 classes 表，lab4 使用）。
 * <p>一对多方：通过 students 集合持有本班全部学生。</p>
 */
@Data
public class Classes {

    /** 主键 */
    private Integer id;

    /** 班级名称 */
    private String name;

    /** 所属年级 */
    private String grade;

    /** 一对多属性：班级内的学生列表 */
    private List<Student> students;
}
