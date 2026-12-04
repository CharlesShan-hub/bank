package com.demo.mybatis.dao;

import com.demo.mybatis.entity.Student;
import com.demo.mybatis.entity.Teacher;
import com.demo.mybatis.utils.MyBatisUtils;
import org.apache.ibatis.session.SqlSession;
import org.junit.Test;

import java.util.List;

import static org.junit.Assert.assertFalse;

/**
 * 实验五单元测试：教师与学生的多对多关联查询。
 */
public class ManyToManyQueryTest {

    /** 学生 -> 教师：查询全部学生及其对应的教师 */
    @Test
    public void testListStudentsWithTeachers() {
        SqlSession session = MyBatisUtils.getSession();
        try {
            StudentDao dao = session.getMapper(StudentDao.class);
            List<Student> students = dao.listStudentsWithTeachers();
            System.out.println("---------- 学生 - 教师 多对多查询结果 ----------");
            for (Student student : students) {
                System.out.println(student.getName() + " 的老师：");
                for (Teacher teacher : student.getTeachers()) {
                    System.out.println("    - " + teacher.getName()
                            + "（" + teacher.getTitle() + "，" + teacher.getSubject() + "）");
                }
            }
            assertFalse(students.isEmpty());
        } finally {
            session.close();
        }
    }

    /** 教师 -> 学生：查询全部教师及其名下的学生 */
    @Test
    public void testListTeachersWithStudents() {
        SqlSession session = MyBatisUtils.getSession();
        try {
            TeacherDao dao = session.getMapper(TeacherDao.class);
            List<Teacher> teachers = dao.listTeachersWithStudents();
            System.out.println("---------- 教师 - 学生 多对多查询结果 ----------");
            for (Teacher teacher : teachers) {
                System.out.println(teacher.getName() + "（" + teacher.getTitle() + "）共 "
                        + teacher.getStudents().size() + " 名学生：");
                for (Student student : teacher.getStudents()) {
                    System.out.println("    - " + student.getName() + "（" + student.getAge() + "岁）");
                }
            }
            assertFalse(teachers.isEmpty());
        } finally {
            session.close();
        }
    }

    /** 按教师姓名：查询该教师及其名下的全部学生 */
    @Test
    public void testListTeachersWithStudentsByName() {
        SqlSession session = MyBatisUtils.getSession();
        try {
            TeacherDao dao = session.getMapper(TeacherDao.class);
            List<Teacher> teachers = dao.listTeachersWithStudentsByName("张伟");
            System.out.println("---------- 按姓名查询教师及其学生：张伟 ----------");
            for (Teacher teacher : teachers) {
                System.out.println(teacher.getName() + "（" + teacher.getTitle() + "）共 "
                        + teacher.getStudents().size() + " 名学生：");
                for (Student student : teacher.getStudents()) {
                    System.out.println("    - " + student.getName() + "（" + student.getAge() + "岁）");
                }
            }
            assertFalse(teachers.isEmpty());
            assertFalse(teachers.get(0).getStudents().isEmpty());
        } finally {
            session.close();
        }
    }
}
