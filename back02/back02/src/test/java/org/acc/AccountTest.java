package org.acc;

import org.acc.dao.AccountDao;
import org.acc.entity.Account;
import org.acc.utils.MyBatisUtils;
import org.apache.ibatis.session.SqlSession;
import org.junit.jupiter.api.Test;

/**
 * 要求2~5：注解方式增删改查单元测试（JUnit5）
 */
class AccountTest {

    /** 要求2(5)：测试根据用户 id 查询账户 */
    @Test
    void testGetAccountByUserId() {
        try (SqlSession session = MyBatisUtils.openSession()) {
            Account account = session.getMapper(AccountDao.class).getAccountByUserId(1);
            System.out.println("查询到账户：" + account);
        }
    }

    /** 要求3(3)：测试根据用户 id 修改余额 */
    @Test
    void testUpdateBalanceByUserId() {
        SqlSession session = MyBatisUtils.openSession();
        try {
            int rows = session.getMapper(AccountDao.class)
                    .updateBalanceByUserId(1, 88888.88);
            session.commit();
            System.out.println("修改 user_id=1 的余额成功，影响行数：" + rows);
        } finally {
            session.close();
        }
    }

    /** 要求4(3)：测试开通新账户 */
    @Test
    void testInsertAccount() {
        SqlSession session = MyBatisUtils.openSession();
        try {
            Account account = new Account();
            account.setUserId(4);
            account.setMoney(2000.00);
            int rows = session.getMapper(AccountDao.class).insertAccount(account);
            session.commit();
            System.out.println("开通账户成功，影响行数：" + rows);
        } finally {
            session.close();
        }
    }

    /** 要求5(3)：测试注销账户 */
    @Test
    void testDeleteAccountByUserId() {
        SqlSession session = MyBatisUtils.openSession();
        try {
            int rows = session.getMapper(AccountDao.class).deleteAccountByUserId(3);
            session.commit();
            System.out.println("注销 user_id=3 的账户成功，影响行数：" + rows);
        } finally {
            session.close();
        }
    }
}
