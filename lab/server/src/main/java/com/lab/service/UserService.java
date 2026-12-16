package com.lab.service;

import com.lab.dao.UserDao;
import com.lab.entity.User;
import com.lab.util.MyBatisUtils;
import org.apache.ibatis.session.SqlSession;

/**
 * 用户业务逻辑（组员1：登录 & 权限模块）
 * Dao 只负责数据库操作，业务判断（如查重、密码校验）都在 Service 层
 */
public class UserService {

    /**
     * 登录：校验用户名密码，成功返回用户对象（存入 Session）
     */
    public User login(String username, String password) {
        try (SqlSession session = MyBatisUtils.openSession()) {
            UserDao dao = session.getMapper(UserDao.class);
            User user = dao.selectByUsername(username);
            if (user == null || !user.getPassword().equals(password)) {
                return null;
            }
            return user;
        }
    }

    /**
     * 注册：先查重，用户名已存在则注册失败
     */
    public String register(User user) {
        try (SqlSession session = MyBatisUtils.openSession()) {
            UserDao dao = session.getMapper(UserDao.class);
            if (dao.selectByUsername(user.getUsername()) != null) {
                return "用户名已存在";
            }
            dao.insert(user);
            session.commit();
            return null;
        }
    }
}
