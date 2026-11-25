package com.demo.mybatis.dao;

import com.demo.mybatis.entity.Student;
import com.demo.mybatis.utils.MyBatisUtils;
import org.apache.ibatis.session.SqlSession;
import org.junit.Test;

import java.util.List;

import static org.junit.Assert.assertFalse;

/**
 * 实验四单元测试：学生的多对一关联查询（student -> classes）。
 */
public class ManyToOneQueryTest {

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
}
