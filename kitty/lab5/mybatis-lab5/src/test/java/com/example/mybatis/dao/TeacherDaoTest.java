package com.example.mybatis.dao;

import com.example.mybatis.entity.Teacher;
import com.example.mybatis.utils.MyBatisUtils;
import org.apache.ibatis.session.SqlSession;
import org.junit.Test;

import java.util.List;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

/**
 * lab5 多对多测试：查询老师及其对应的学生信息
 */
public class TeacherDaoTest {

    /** 查询所有老师及其名下的学生 */
    @Test
    public void testGetTeacherWithStudents() {
        try (SqlSession session = MyBatisUtils.openSession()) {
            TeacherDao dao = session.getMapper(TeacherDao.class);
            List<Teacher> teachers = dao.getTeacherWithStudents();
            System.out.println("===== 老师信息及名下的学生（多对多）=====");
            for (Teacher teacher : teachers) {
                System.out.println(teacher.getName() + "（" + teacher.getTitle() + "）共 "
                        + teacher.getStudents().size() + " 名学生：");
                teacher.getStudents().forEach(s -> System.out.println("    - " + s.getName() + "（" + s.getAge() + "岁）"));
            }
            assertNotNull(teachers);
            assertTrue(teachers.size() >= 1);
        }
    }

    /** 根据老师姓名查询该老师对应的所有学生 */
    @Test
    public void testGetTeacherWithStudentsByName() {
        try (SqlSession session = MyBatisUtils.openSession()) {
            TeacherDao dao = session.getMapper(TeacherDao.class);
            List<Teacher> teachers = dao.getTeacherWithStudentsByName("张伟");
            System.out.println("===== 按姓名查询老师及其学生：张伟 =====");
            for (Teacher teacher : teachers) {
                System.out.println(teacher.getName() + "（" + teacher.getTitle() + "）共 "
                        + teacher.getStudents().size() + " 名学生：");
                teacher.getStudents().forEach(s -> System.out.println("    - " + s.getName() + "（" + s.getAge() + "岁）"));
            }
            assertFalse(teachers.isEmpty());
            assertFalse(teachers.get(0).getStudents().isEmpty());
        }
    }
}
