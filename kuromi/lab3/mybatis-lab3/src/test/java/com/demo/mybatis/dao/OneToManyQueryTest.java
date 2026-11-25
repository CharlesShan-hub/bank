package com.demo.mybatis.dao;

import com.demo.mybatis.entity.Classes;
import com.demo.mybatis.entity.Student;
import com.demo.mybatis.utils.MyBatisUtils;
import org.apache.ibatis.session.SqlSession;
import org.junit.Test;

import java.util.List;

import static org.junit.Assert.assertFalse;

/**
 * lab4 单元测试：student 与 classes 的多对一 / 一对多关联查询。
 */
public class OneToManyQueryTest {

    /** 多对一：学生 -> 所属班级 */
    @Test
    public void testListStudentsWithClass() {
        SqlSession session = MyBatisUtils.getSession();
        try {
            StudentDao dao = session.getMapper(StudentDao.class);
            List<Student> students = dao.listStudentsWithClass();
            System.out.println("---------- 学生 - 班级 多对一查询结果 ----------");
            for (Student student : students) {
                System.out.println(student.getName() + " 属于 "
                        + student.getClasses().getName());
            }
            assertFalse(students.isEmpty());
        } finally {
            session.close();
        }
    }

    /** 一对多：班级 -> 班内学生集合 */
    @Test
    public void testListClassesWithStudents() {
        SqlSession session = MyBatisUtils.getSession();
        try {
            ClassesDao dao = session.getMapper(ClassesDao.class);
            List<Classes> classesList = dao.listClassesWithStudents();
            System.out.println("---------- 班级 - 学生 一对多查询结果 ----------");
            for (Classes classes : classesList) {
                System.out.println(classes.getName() + "（" + classes.getGrade()
                        + "），学生 " + classes.getStudents().size() + " 人：");
                for (Student student : classes.getStudents()) {
                    System.out.println("  · " + student.getName());
                }
            }
            assertFalse(classesList.isEmpty());
        } finally {
            session.close();
        }
    }
}
