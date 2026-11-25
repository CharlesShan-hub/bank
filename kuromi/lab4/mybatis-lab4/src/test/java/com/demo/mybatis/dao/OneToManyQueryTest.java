package com.demo.mybatis.dao;

import com.demo.mybatis.entity.Classes;
import com.demo.mybatis.entity.Student;
import com.demo.mybatis.utils.MyBatisUtils;
import org.apache.ibatis.session.SqlSession;
import org.junit.Test;

import java.util.List;

import static org.junit.Assert.assertFalse;

/**
 * 实验四单元测试：班级的一对多关联查询（classes -> student 集合）。
 */
public class OneToManyQueryTest {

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
