package com.demo.mybatis.dao;

import com.demo.mybatis.entity.Classes;

import java.util.List;

/**
 * 班级数据访问接口（lab4）。
 */
public interface ClassesDao {

    /** 查询全部班级，并封装班内学生集合（一对多） */
    List<Classes> listClassesWithStudents();
}
