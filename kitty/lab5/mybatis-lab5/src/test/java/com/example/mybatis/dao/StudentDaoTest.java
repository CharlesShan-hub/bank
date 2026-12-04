package com.example.mybatis.dao;

import com.example.mybatis.entity.Student;
import com.example.mybatis.utils.MyBatisUtils;
import org.apache.ibatis.session.SqlSession;
import org.junit.Test;

import java.util.List;

import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

/**
 * lab5 多对多测试：查询所有学生及其对应的老师信息
 */
public class StudentDaoTest {

    @Test
    public void testGetStudentWithTeachers() {
        try (SqlSession session = MyBatisUtils.openSession()) {
            StudentDao dao = session.getMapper(StudentDao.class);
            List<Student> students = dao.getStudentWithTeachers();
            System.out.println("===== 学生信息及对应的老师（多对多）=====");
            for (Student student : students) {
                System.out.println(student.getName() + " 的老师：");
                student.getTeachers().forEach(t ->
                        System.out.println("    - " + t.getName() + "（" + t.getTitle() + "，" + t.getSubject() + "）"));
            }
            assertNotNull(students);
            assertTrue(students.size() >= 1);
        }
    }
}
