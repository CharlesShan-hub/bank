package com.example.mybatis.dao;

import com.example.mybatis.entity.User;
import com.example.mybatis.utils.MyBatisUtils;
import org.apache.ibatis.session.SqlSession;
import org.junit.Test;

import java.util.List;

import static org.junit.Assert.assertNotNull;

/**
 * lab3：一对一关联查询测试（user + user_card）
 */
public class UserCardQueryTest {

    /** 查询所有用户及其身份信息 */
    @Test
    public void testGetUserWithCard() {
        try (SqlSession session = MyBatisUtils.openSession()) {
            UserDao dao = session.getMapper(UserDao.class);
            List<User> users = dao.getUserWithCard();
            System.out.println("===== 用户与身份信息（一对一）=====");
            for (User user : users) {
                // UserCard 为空说明该用户没有身份卡（left join 保留）
                System.out.println(user.getUsername() + " -> "
                        + (user.getUserCard() == null
                        ? "暂无身份信息"
                        : user.getUserCard().getRealName() + " / " + user.getUserCard().getIdCardNo()));
            }
            assertNotNull(users);
        }
    }
}
