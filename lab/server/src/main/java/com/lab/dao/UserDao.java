package com.lab.dao;

import com.lab.entity.User;
import org.apache.ibatis.annotations.Param;

/**
 * 用户表数据访问接口（组员1：登录 & 权限模块）
 */
public interface UserDao {

    /** 根据用户名查询（登录、注册查重用） */
    User selectByUsername(@Param("username") String username);

    /** 新增用户（注册） */
    int insert(User user);

    /** 批量清除成员的社团归属（删除社团时调用，先清外键） */
    int clearClubByClubIds(@Param("clubIds") java.util.List<Integer> clubIds);
}
