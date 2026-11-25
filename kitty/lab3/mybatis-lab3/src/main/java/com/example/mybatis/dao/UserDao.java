package com.example.mybatis.dao;

import com.example.mybatis.entity.User;

import java.util.List;

/**
 * UserDao：lab1 的 XML 方式 CRUD + lab3 的一对一关联查询
 */
public interface UserDao {

    /** lab1：根据 id 查询用户信息 */
    User getUserById(Integer id);

    /** lab1：根据 id 删除用户 */
    int deleteById(Integer id);

    /** lab1：新增用户 */
    int insertUser(User user);

    /** lab1：根据 id 修改用户信息 */
    int updateUserById(User user);

    /** lab3：查询所有用户信息及其对应的身份信息（一对一关联） */
    List<User> getUserWithCard();
}
