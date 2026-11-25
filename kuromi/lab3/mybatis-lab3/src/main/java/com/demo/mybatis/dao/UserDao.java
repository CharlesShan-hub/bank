package com.demo.mybatis.dao;

import com.demo.mybatis.entity.User;

import java.util.List;

/**
 * 用户数据访问接口。
 * <p>lab1：四个单表 CRUD 方法（SQL 由 UserMapper.xml 提供）；
 * lab3：追加一对一关联查询方法 listUsersWithCard。</p>
 */
public interface UserDao {

    /** 根据 id 查询单个用户 */
    User getUserById(Integer id);

    /** 根据 id 删除用户，返回受影响行数 */
    int deleteById(Integer id);

    /** 插入用户，自增主键回填到实体 id 属性 */
    int insertUser(User user);

    /** 根据 id 更新用户信息 */
    int updateUserById(User user);

    /** lab3：查询全部用户并同时封装其身份信息（一对一） */
    List<User> listUsersWithCard();
}
