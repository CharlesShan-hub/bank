package org.demo;

import org.apache.ibatis.session.SqlSession;
import org.demo.dao.UserDao;
import org.demo.entity.User;
import org.demo.utils.MyBatisUtils;
import org.junit.jupiter.api.Test;

/**
 * 要求2~5：MyBatis 增删改查单元测试（JUnit5）
 */
class UserTest {

    /** 要求2(5)：测试根据 id 查询用户 */
    @Test
    void testGetUserById() {
        try (SqlSession session = MyBatisUtils.openSession()) {
            User user = session.getMapper(UserDao.class).getUserById(1);
            System.out.println("查询到用户：" + user);
        }
    }

    /** 要求3(3)：测试根据 id 删除用户 */
    @Test
    void testDeleteById() {
        SqlSession session = MyBatisUtils.openSession();
        try {
            int rows = session.getMapper(UserDao.class).deleteById(3);
            session.commit();
            System.out.println("删除 id=3 的用户成功，影响行数：" + rows);
        } finally {
            session.close();
        }
    }

    /** 要求4(3)：测试新增用户 */
    @Test
    void testInsertUser() {
        SqlSession session = MyBatisUtils.openSession();
        try {
            User user = new User();
            user.setName("赵六");
            user.setAge(25);
            user.setEmail("zhaoliu@163.com");
            int rows = session.getMapper(UserDao.class).insertUser(user);
            session.commit();
            System.out.println("新增用户成功，影响行数：" + rows + "，自增 id：" + user.getId());
        } finally {
            session.close();
        }
    }

    /** 要求5(3)：测试根据 id 修改用户 */
    @Test
    void testUpdateUserById() {
        SqlSession session = MyBatisUtils.openSession();
        try {
            User user = new User();
            user.setId(2);
            user.setName("李四_new");
            user.setAge(23);
            user.setEmail("lisi_new@163.com");
            int rows = session.getMapper(UserDao.class).updateUserById(user);
            session.commit();
            System.out.println("修改 id=2 的用户成功，影响行数：" + rows);
        } finally {
            session.close();
        }
    }
}
