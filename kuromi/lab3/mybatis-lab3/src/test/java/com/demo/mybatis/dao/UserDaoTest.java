package com.demo.mybatis.dao;

import com.demo.mybatis.entity.User;
import com.demo.mybatis.utils.MyBatisUtils;
import org.apache.ibatis.session.SqlSession;
import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;

/**
 * lab1 单元测试：UserDao 的四个 CRUD 方法。
 * <p>提醒：新增/修改/删除用例会真实修改数据库，如需恢复演示数据，
 * 重新执行工程 sql 目录下的 init.sql 即可。</p>
 */
public class UserDaoTest {

    /** 验证按主键查询 */
    @Test
    public void testGetUserById() {
        SqlSession session = MyBatisUtils.getSession();
        try {
            UserDao dao = session.getMapper(UserDao.class);
            User user = dao.getUserById(2);
            System.out.println("查询 id=2 的用户 => " + user);
            assertNotNull("id=2 的用户应当存在", user);
        } finally {
            session.close();
        }
    }

    /** 验证插入并检查主键回填 */
    @Test
    public void testInsertUser() {
        SqlSession session = MyBatisUtils.getSession();
        try {
            UserDao dao = session.getMapper(UserDao.class);
            User user = new User();
            user.setUsername("testuser");
            user.setPassword("pass8888");
            user.setRole("user");
            int rows = dao.insertUser(user);
            session.commit();
            System.out.println("插入行数=" + rows + "，回填主键=" + user.getId());

            User inserted = dao.getUserById(user.getId());
            System.out.println("插入后回查 => " + inserted);
            assertEquals("testuser", inserted.getUsername());
        } finally {
            session.close();
        }
    }

    /** 验证按主键更新 */
    @Test
    public void testUpdateUserById() {
        SqlSession session = MyBatisUtils.getSession();
        try {
            UserDao dao = session.getMapper(UserDao.class);
            User user = dao.getUserById(3);
            user.setPassword("new123456");
            int rows = dao.updateUserById(user);
            session.commit();
            System.out.println("更新行数=" + rows + "，更新后 => " + dao.getUserById(3));
            assertEquals(1, rows);
        } finally {
            session.close();
        }
    }

    /** 验证按主键删除，删除后回查应为空 */
    @Test
    public void testDeleteById() {
        SqlSession session = MyBatisUtils.getSession();
        try {
            UserDao dao = session.getMapper(UserDao.class);
            System.out.println("删除前 id=4 => " + dao.getUserById(4));
            int rows = dao.deleteById(4);
            session.commit();
            System.out.println("删除行数=" + rows);
            assertNull("删除后 id=4 应当查不到", dao.getUserById(4));
        } finally {
            session.close();
        }
    }
}
