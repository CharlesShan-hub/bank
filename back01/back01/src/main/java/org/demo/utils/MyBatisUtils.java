package org.demo.utils;

import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;

import java.io.IOException;

/**
 * MyBatis 会话工具类：静态加载全局配置，统一提供 SqlSession
 */
public class MyBatisUtils {

    private static final SqlSessionFactory FACTORY;

    static {
        try {
            // 类加载时读取 mybatis-config.xml，只构建一次工厂
            FACTORY = new SqlSessionFactoryBuilder()
                    .build(Resources.getResourceAsStream("mybatis-config.xml"));
        } catch (IOException e) {
            throw new RuntimeException("加载 mybatis-config.xml 失败", e);
        }
    }

    /** 获取一次数据库会话 */
    public static SqlSession openSession() {
        return FACTORY.openSession();
    }
}
