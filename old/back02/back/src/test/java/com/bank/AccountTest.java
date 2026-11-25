package com.bank;

import com.bank.dao.AccountDao;
import com.bank.entity.Account;
import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;
import org.junit.BeforeClass;
import org.junit.Test;

import java.io.IOException;
import java.io.InputStream;

/**
 * 要求2~5：注解方式增删改查单元测试（JUnit4）
 */
public class AccountTest {

    private static SqlSessionFactory factory;

    /** 测试类启动时加载全局配置，构建 SqlSessionFactory，全程共用 */
    @BeforeClass
    public static void init() throws IOException {
        InputStream in = Resources.getResourceAsStream("mybatis-config.xml");
        factory = new SqlSessionFactoryBuilder().build(in);
    }

    /** 每个测试方法独立开启一次会话 */
    private SqlSession openSession() {
        return factory.openSession();
    }

    /** 要求2(5)：测试根据用户 id 查询账户 */
    @Test
    public void testGetAccountByUserId() {
        try (SqlSession session = openSession()) {
            Account account = session.getMapper(AccountDao.class).getAccountByUserId(1);
            System.out.println("查询结果：" + account);
        }
    }

    /** 要求3(3)：测试根据用户 id 修改余额 */
    @Test
    public void testUpdateBalanceByUserId() {
        SqlSession session = openSession();
        try {
            int rows = session.getMapper(AccountDao.class)
                    .updateBalanceByUserId(1, 9999.99);
            session.commit();
            System.out.println("修改 user_id=1 的余额成功，影响行数：" + rows);
        } finally {
            session.close();
        }
    }

    /** 要求4(3)：测试开通新账户 */
    @Test
    public void testInsertAccount() {
        SqlSession session = openSession();
        try {
            Account account = new Account();
            account.setUserId(4);
            account.setBalance(1000.00);
            int rows = session.getMapper(AccountDao.class).insertAccount(account);
            session.commit();
            System.out.println("开通账户成功，影响行数：" + rows + "，自增 id：" + account.getId());
        } finally {
            session.close();
        }
    }

    /** 要求5(3)：测试注销账户 */
    @Test
    public void testDeleteAccountByUserId() {
        SqlSession session = openSession();
        try {
            int rows = session.getMapper(AccountDao.class).deleteAccountByUserId(3);
            session.commit();
            System.out.println("注销 user_id=3 的账户成功，影响行数：" + rows);
        } finally {
            session.close();
        }
    }
}
