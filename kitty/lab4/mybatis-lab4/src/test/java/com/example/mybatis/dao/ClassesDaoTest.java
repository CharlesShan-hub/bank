package com.example.mybatis.dao;

import com.example.mybatis.entity.Classes;
import com.example.mybatis.utils.MyBatisUtils;
import org.apache.ibatis.session.SqlSession;
import org.junit.Test;

import java.util.List;

import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

/**
 * lab4 一对多测试：查询所有班级信息及该班级所有学生信息
 */
public class ClassesDaoTest {

    @Test
    public void testGetClassesWithStudents() {
        try (SqlSession session = MyBatisUtils.openSession()) {
            ClassesDao dao = session.getMapper(ClassesDao.class);
            List<Classes> classes = dao.getClassesWithStudents();
            System.out.println("===== 班级信息及班内学生（一对多）=====");
            for (Classes cls : classes) {
                System.out.println(cls.getName() + "（" + cls.getGrade() + "）共 " + cls.getStudents().size() + " 名学生：");
                cls.getStudents().forEach(s -> System.out.println("    - " + s.getName()));
            }
            assertNotNull(classes);
            assertTrue(classes.size() >= 1);
        }
    }
}
