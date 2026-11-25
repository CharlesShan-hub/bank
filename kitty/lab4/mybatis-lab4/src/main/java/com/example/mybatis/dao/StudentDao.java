package com.example.mybatis.dao;

import com.example.mybatis.entity.Student;

import java.util.List;

/**
 * StudentDao：查询所有学生信息及学生所属班级信息（多对一）
 */
public interface StudentDao {

    List<Student> getStudentWithClass();
}
