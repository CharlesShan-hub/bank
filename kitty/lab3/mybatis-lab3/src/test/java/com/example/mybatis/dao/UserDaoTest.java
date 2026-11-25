package com.example.mybatis.dao;

import com.example.mybatis.entity.User;
import com.example.mybatis.utils.MyBatisUtils;
import org.apache.ibatis.session.SqlSession;
import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;

/**
 * lab1：UserDao 的单元测试（XML 方式 CRUD）
 * 注意：增删改的测试会改动数据，截图前可重新执行 sql/init.sql 恢复初始数据
 */
public class UserDaoTest {

    /** 测试 1：根据 id 查询用户 */
    @Test
    public void testGetUserById() {
        try (SqlSession session = MyBatisUtils.openSession()) {
            UserDao dao = session.getMapper(UserDao.class);
            User user = dao.getUserById(1);
            System.out.println("根据 id=1 查询到的用户：" + user);
            assertNotNull(user);
            assertEquals("admin", user.getUsername());
        }
    }

    /** 测试 2：新增用户，随后回查验证插入成功 */
    @Test
    public void testInsertUser() {
        try (SqlSession session = MyBatisUtils.openSession()) {
            UserDao dao = session.getMapper(UserDao.class);
            User user = new User();
            user.setUsername("zhaoliu");
            user.setPassword("123456");
            user.setRole("user");
            int rows = dao.insertUser(user);
            session.commit();
            System.out.println("新增用户行数：" + rows + "，自增主键回填 id=" + user.getId());

            User dbUser = dao.getUserById(user.getId());
            System.out.println("回查结果：" + dbUser);
            assertEquals("zhaoliu", dbUser.getUsername());
        }
    }

    /** 测试 3：根据 id 修改用户信息 */
    @Test
    public void testUpdateUserById() {
        try (SqlSession session = MyBatisUtils.openSession()) {
            UserDao dao = session.getMapper(UserDao.class);
            User user = dao.getUserById(2);
            user.setPassword("888888");
            int rows = dao.updateUserById(user);
            session.commit();
            System.out.println("修改行数：" + rows + "，修改后：" + dao.getUserById(2));
            assertEquals(1, rows);
        }
    }

    /** 测试 4：根据 id 删除用户，删除后回查应为 null */
    @Test
    public void testDeleteById() {
        try (SqlSession session = MyBatisUtils.openSession()) {
            UserDao dao = session.getMapper(UserDao.class);
            int rows = dao.deleteById(4);
            session.commit();
            System.out.println("删除行数：" + rows);
            User gone = dao.getUserById(4);
            System.out.println("删除后回查 id=4：" + gone);
            assertNull(gone);
        }
    }
}
