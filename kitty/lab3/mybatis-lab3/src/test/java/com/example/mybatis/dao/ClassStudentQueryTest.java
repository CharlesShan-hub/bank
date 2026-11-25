package com.example.mybatis.dao;

import com.example.mybatis.entity.Classes;
import com.example.mybatis.entity.Student;
import com.example.mybatis.utils.MyBatisUtils;
import org.apache.ibatis.session.SqlSession;
import org.junit.Test;

import java.util.List;

import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

/**
 * lab4：一对多 / 多对一关联查询测试（classes + student）
 */
public class ClassStudentQueryTest {

    /** 多对一：查询所有学生及其所属班级 */
    @Test
    public void testGetStudentWithClass() {
        try (SqlSession session = MyBatisUtils.openSession()) {
            StudentDao dao = session.getMapper(StudentDao.class);
            List<Student> students = dao.getStudentWithClass();
            System.out.println("===== 学生与班级（多对一）=====");
            for (Student student : students) {
                System.out.println(student.getName() + " -> "
                        + student.getClasses().getName() + "（" + student.getClasses().getGrade() + "）");
            }
            assertNotNull(students);
        }
    }

    /** 一对多：查询所有班级及其包含的学生 */
    @Test
    public void testGetClassesWithStudents() {
        try (SqlSession session = MyBatisUtils.openSession()) {
            ClassesDao dao = session.getMapper(ClassesDao.class);
            List<Classes> classes = dao.getClassesWithStudents();
            System.out.println("===== 班级与学生（一对多）=====");
            for (Classes cls : classes) {
                System.out.println(cls.getName() + "（" + cls.getGrade() + "）共 " + cls.getStudents().size() + " 名学生：");
                cls.getStudents().forEach(s -> System.out.println("    - " + s.getName()));
            }
            assertTrue(classes.size() >= 1);
        }
    }
}
