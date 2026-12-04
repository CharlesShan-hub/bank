package com.demo.mybatis.utils;

import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;

import java.io.IOException;
import java.io.Reader;

/**
 * 会话工具类。
 * <p>SqlSessionFactory 是重量级对象，整个工程只创建一次（静态初始化块保证单例）；
 * SqlSession 是轻量级、非线程安全的对象，遵循"一次业务调用一个会话，用完即关"的原则。</p>
 */
public class MyBatisUtils {

    private static SqlSessionFactory factory;

    static {
        try {
            Reader reader = Resources.getResourceAsReader("mybatis-config.xml");
            factory = new SqlSessionFactoryBuilder().build(reader);
            reader.close();
        } catch (IOException e) {
            // 配置文件缺失或格式错误时，尽快在启动阶段暴露问题
            throw new RuntimeException("读取 mybatis-config.xml 失败", e);
        }
    }

    /** 获取开启手动提交模式的会话，增删改完成后需调用 session.commit() */
    public static SqlSession getSession() {
        return factory.openSession();
    }

    /** 获取指定提交模式的会话：autoCommit = true 时无需手动 commit */
    public static SqlSession getSession(boolean autoCommit) {
        return factory.openSession(autoCommit);
    }
}
