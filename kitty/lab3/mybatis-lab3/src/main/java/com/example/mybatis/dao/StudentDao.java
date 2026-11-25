package com.example.mybatis.dao;

import com.example.mybatis.entity.Student;

import java.util.List;

/**
 * StudentDao：lab4 查询所有学生及其所属班级（多对一）
 */
public interface StudentDao {

    List<Student> getStudentWithClass();
}
