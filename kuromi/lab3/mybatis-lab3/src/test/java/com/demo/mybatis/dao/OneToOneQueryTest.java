package com.demo.mybatis.dao;

import com.demo.mybatis.entity.User;
import com.demo.mybatis.utils.MyBatisUtils;
import org.apache.ibatis.session.SqlSession;
import org.junit.Test;

import java.util.List;

import static org.junit.Assert.assertFalse;

/**
 * lab3 单元测试：user 与 user_card 的一对一关联查询。
 */
public class OneToOneQueryTest {

    /** 查询全部用户及其身份卡信息，逐一打印关联结果 */
    @Test
    public void testListUsersWithCard() {
        SqlSession session = MyBatisUtils.getSession();
        try {
            UserDao dao = session.getMapper(UserDao.class);
            List<User> users = dao.listUsersWithCard();
            System.out.println("---------- 用户 - 身份卡 一对一查询结果 ----------");
            for (User user : users) {
                if (user.getUserCard() == null) {
                    System.out.println("用户 " + user.getUsername() + " 未登记身份卡");
                } else {
                    System.out.println("用户 " + user.getUsername() + " 的身份卡："
                            + user.getUserCard().getRealName()
                            + "（" + user.getUserCard().getIdCardNo() + "）");
                }
            }
            assertFalse(users.isEmpty());
        } finally {
            session.close();
        }
    }
}
