package com.example.mybatis.dao;

import com.example.mybatis.entity.Student;

import java.util.List;

/**
 * StudentDao：查询所有学生及其对应的老师信息（多对多）
 */
public interface StudentDao {

    List<Student> getStudentWithTeachers();
}
