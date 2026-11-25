package com.example.mybatis.dao;

import com.example.mybatis.entity.Classes;

import java.util.List;

/**
 * ClassesDao：lab4 查询所有班级及其包含的学生（一对多）
 */
public interface ClassesDao {

    List<Classes> getClassesWithStudents();
}
