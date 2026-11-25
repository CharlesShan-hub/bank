package com.demo.mybatis.dao;

import com.demo.mybatis.entity.Student;

import java.util.List;

/**
 * 学生数据访问接口（lab4）。
 */
public interface StudentDao {

    /** 查询全部学生，并封装其所属班级（多对一） */
    List<Student> listStudentsWithClass();
}
