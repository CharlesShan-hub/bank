package com.example.mybatis.dao;

import com.example.mybatis.entity.Account;
import com.example.mybatis.utils.MyBatisUtils;
import org.apache.ibatis.session.SqlSession;
import org.junit.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

/**
 * lab2：AccountDao 的单元测试（注解方式 CRUD）
 */
public class AccountDaoTest {

    /** 测试 1：根据用户 id 查询账户 */
    @Test
    public void testGetAccountByUserId() {
        try (SqlSession session = MyBatisUtils.openSession()) {
            AccountDao dao = session.getMapper(AccountDao.class);
            List<Account> accounts = dao.getAccountByUserId(2);
            System.out.println("用户 id=2 的账户：" + accounts);
            assertTrue(accounts.size() >= 1);
        }
    }

    /** 测试 2：根据用户 id 修改账户余额 */
    @Test
    public void testUpdateBalanceByUserId() {
        try (SqlSession session = MyBatisUtils.openSession()) {
            AccountDao dao = session.getMapper(AccountDao.class);
            int rows = dao.updateBalanceByUserId(2, new BigDecimal("5200.00"));
            session.commit();
            System.out.println("余额修改行数：" + rows);
            System.out.println("修改后账户：" + dao.getAccountByUserId(2));
            assertEquals(1, rows);
        }
    }

    /** 测试 3：开通新账户 */
    @Test
    public void testInsertAccount() {
        try (SqlSession session = MyBatisUtils.openSession()) {
            AccountDao dao = session.getMapper(AccountDao.class);
            Account account = new Account();
            account.setUserId(3);
            account.setAccountNo("621600000030");
            account.setBalance(new BigDecimal("100.00"));
            int rows = dao.insertAccount(account);
            session.commit();
            System.out.println("开户行数：" + rows + "，自增主键回填 id=" + account.getId());
            System.out.println("回查用户 id=3 的账户：" + dao.getAccountByUserId(3));
        }
    }

    /** 测试 4：根据用户 id 注销（删除）账户 */
    @Test
    public void testDeleteAccountByUserId() {
        try (SqlSession session = MyBatisUtils.openSession()) {
            AccountDao dao = session.getMapper(AccountDao.class);
            int rows = dao.deleteAccountByUserId(3);
            session.commit();
            System.out.println("注销账户行数：" + rows);
            System.out.println("删除后回查：" + dao.getAccountByUserId(3));
        }
    }
}
