package com.example.mybatis.dao;

import com.example.mybatis.entity.Student;
import com.example.mybatis.utils.MyBatisUtils;
import org.apache.ibatis.session.SqlSession;
import org.junit.Test;

import java.util.List;

import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

/**
 * lab4 多对一测试：查询所有学生及其所属班级信息
 */
public class StudentDaoTest {

    @Test
    public void testGetStudentWithClass() {
        try (SqlSession session = MyBatisUtils.openSession()) {
            StudentDao dao = session.getMapper(StudentDao.class);
            List<Student> students = dao.getStudentWithClass();
            System.out.println("===== 学生信息及所属班级（多对一）=====");
            for (Student student : students) {
                System.out.println(student.getName() + " -> "
                        + student.getClasses().getName() + "（" + student.getClasses().getGrade() + "）");
            }
            assertNotNull(students);
            assertTrue(students.size() >= 1);
        }
    }
}
