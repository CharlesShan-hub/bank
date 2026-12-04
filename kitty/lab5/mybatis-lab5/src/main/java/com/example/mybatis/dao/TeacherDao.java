package com.example.mybatis.dao;

import com.example.mybatis.entity.Teacher;

import java.util.List;

/**
 * TeacherDao：查询老师及其对应的学生信息（多对多）
 */
public interface TeacherDao {

    /** 查询所有老师及其名下的学生 */
    List<Teacher> getTeacherWithStudents();

    /** 根据老师姓名查询该老师及其对应的所有学生 */
    List<Teacher> getTeacherWithStudentsByName(String name);
}
