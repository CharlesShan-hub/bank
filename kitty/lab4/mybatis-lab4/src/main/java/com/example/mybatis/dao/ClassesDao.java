package com.example.mybatis.dao;

import com.example.mybatis.entity.Classes;

import java.util.List;

/**
 * ClassesDao：查询所有班级信息及该班级所有学生信息（一对多）
 */
public interface ClassesDao {

    List<Classes> getClassesWithStudents();
}
