package com.example.mybatis.utils;

import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;

import java.io.IOException;
import java.io.Reader;

/**
 * MyBatis 工具类：SqlSessionFactory 全局单例，业务中每次操作单独开启 SqlSession
 */
public class MyBatisUtils {

    private static final SqlSessionFactory FACTORY;

    static {
        try (Reader reader = Resources.getResourceAsReader("mybatis-config.xml")) {
            FACTORY = new SqlSessionFactoryBuilder().build(reader);
        } catch (IOException e) {
            throw new ExceptionInInitializerError("加载 mybatis-config.xml 失败：" + e.getMessage());
        }
    }

    private MyBatisUtils() {
    }

    /** 默认关闭自动提交，增删改需要手动 commit */
    public static SqlSession openSession() {
        return FACTORY.openSession();
    }

    /** 可指定是否自动提交 */
    public static SqlSession openSession(boolean autoCommit) {
        return FACTORY.openSession(autoCommit);
    }
}
