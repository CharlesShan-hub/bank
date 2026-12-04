package com.demo.mybatis.dao;

import com.demo.mybatis.entity.Teacher;

import java.util.List;

/**
 * 教师数据访问接口（实验五）。
 */
public interface TeacherDao {

    /** 查询全部教师，并封装其名下的学生（多对多） */
    List<Teacher> listTeachersWithStudents();

    /** 根据教师姓名查询该教师及其名下的全部学生 */
    List<Teacher> listTeachersWithStudentsByName(String name);
}
