package com.back.dao;

import com.back.entity.User;

/**
 * 用户表数据访问接口
 * 要求2~5：四个抽象方法，SQL 全部写在 UserMapper.xml 中
 */
public interface UserDao {

    /** 要求2(2)：根据 id 查询用户信息的抽象方法 */
    User getUserById(Integer id);

    /** 要求3(1)：根据 id 删除用户的抽象方法 */
    int deleteById(Integer id);

    /** 要求4(1)：新增用户的抽象方法 */
    int insertUser(User user);

    /** 要求5(1)：根据 id 修改用户信息的抽象方法 */
    int updateUserById(User user);
}
