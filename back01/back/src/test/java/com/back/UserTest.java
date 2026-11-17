package com.back;

import com.back.dao.UserDao;
import com.back.entity.User;
import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;
import org.junit.BeforeClass;
import org.junit.Test;

import java.io.IOException;
import java.io.InputStream;

/**
 * 要求2~5：MyBatis 增删改查单元测试（JUnit4）
 */
public class UserTest {

    private static SqlSessionFactory factory;

    /** 测试类启动时加载全局配置，构建 SqlSessionFactory，全程共用 */
    @BeforeClass
    public static void init() throws IOException {
        InputStream in = Resources.getResourceAsStream("mybatis-config.xml");
        factory = new SqlSessionFactoryBuilder().build(in);
    }

    /** 每个测试方法独立开启一次会话 */
    private SqlSession openSession() {
        return factory.openSession();
    }

    /** 要求2(5)：测试根据 id 查询用户 */
    @Test
    public void testGetUserById() {
        try (SqlSession session = openSession()) {
            User user = session.getMapper(UserDao.class).getUserById(1);
            System.out.println("查询结果：" + user);
        }
    }

    /** 要求3(3)：测试根据 id 删除用户 */
    @Test
    public void testDeleteById() {
        SqlSession session = openSession();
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
    public void testInsertUser() {
        SqlSession session = openSession();
        try {
            User user = new User();
            user.setUsername("zhaoliu");
            user.setPassword("888888");
            user.setPhone("13800000006");
            int rows = session.getMapper(UserDao.class).insertUser(user);
            session.commit();
            System.out.println("新增用户成功，影响行数：" + rows + "，自增 id：" + user.getId());
        } finally {
            session.close();
        }
    }

    /** 要求5(3)：测试根据 id 修改用户 */
    @Test
    public void testUpdateUserById() {
        SqlSession session = openSession();
        try {
            User user = new User();
            user.setId(2);
            user.setUsername("lisi_new");
            user.setPassword("666666");
            user.setPhone("13800000222");
            int rows = session.getMapper(UserDao.class).updateUserById(user);
            session.commit();
            System.out.println("修改 id=2 的用户成功，影响行数：" + rows);
        } finally {
            session.close();
        }
    }
}
