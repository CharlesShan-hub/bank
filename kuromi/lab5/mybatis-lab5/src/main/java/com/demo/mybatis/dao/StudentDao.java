package com.demo.mybatis.dao;

import com.demo.mybatis.entity.Student;

import java.util.List;

/**
 * 学生数据访问接口（实验五）。
 */
public interface StudentDao {

    /** 查询全部学生，并封装其对应的教师（多对多） */
    List<Student> listStudentsWithTeachers();
}
