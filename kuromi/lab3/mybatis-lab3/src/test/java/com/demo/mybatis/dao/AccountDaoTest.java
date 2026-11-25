package com.demo.mybatis.dao;

import com.demo.mybatis.entity.Account;
import com.demo.mybatis.utils.MyBatisUtils;
import org.apache.ibatis.session.SqlSession;
import org.junit.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;

/**
 * lab2 单元测试：AccountDao 注解方式的四个方法。
 */
public class AccountDaoTest {

    /** 验证按用户 id 查询账户列表 */
    @Test
    public void testGetAccountByUserId() {
        SqlSession session = MyBatisUtils.getSession();
        try {
            AccountDao dao = session.getMapper(AccountDao.class);
            List<Account> list = dao.getAccountByUserId(2);
            System.out.println("用户 2 名下账户 => " + list);
            assertFalse("用户 2 应至少持有一个账户", list.isEmpty());
        } finally {
            session.close();
        }
    }

    /** 验证按用户 id 修改余额（操作 user=4 的账户，与其他用例互不影响，保证测试顺序无关） */
    @Test
    public void testUpdateBalanceByUserId() {
        SqlSession session = MyBatisUtils.getSession();
        try {
            AccountDao dao = session.getMapper(AccountDao.class);
            int rows = dao.updateBalanceByUserId(4, new BigDecimal("888.88"));
            session.commit();
            System.out.println("余额更新行数=" + rows);
            System.out.println("更新后账户 => " + dao.getAccountByUserId(4));
            assertEquals(1, rows);
        } finally {
            session.close();
        }
    }

    /** 验证开立新账户 */
    @Test
    public void testInsertAccount() {
        SqlSession session = MyBatisUtils.getSession();
        try {
            AccountDao dao = session.getMapper(AccountDao.class);
            Account account = new Account();
            account.setUserId(2);
            account.setAccountNo("62220223020103");
            account.setBalance(new BigDecimal("500.00"));
            int rows = dao.insertAccount(account);
            session.commit();
            System.out.println("开户行数=" + rows + "，回填主键=" + account.getId());
            System.out.println("用户 2 现有账户 => " + dao.getAccountByUserId(2));
        } finally {
            session.close();
        }
    }

    /** 验证按用户 id 删除账户 */
    @Test
    public void testDeleteAccountByUserId() {
        SqlSession session = MyBatisUtils.getSession();
        try {
            AccountDao dao = session.getMapper(AccountDao.class);
            int rows = dao.deleteAccountByUserId(3);
            session.commit();
            System.out.println("注销账户行数=" + rows);
            System.out.println("注销后用户 3 账户 => " + dao.getAccountByUserId(3));
        } finally {
            session.close();
        }
    }
}
