package com.example.mybatis.dao;

import com.example.mybatis.entity.Account;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.math.BigDecimal;
import java.util.List;

/**
 * AccountDao：lab2 的注解方式 CRUD，SQL 直接写在方法上
 */
public interface AccountDao {

    /** 根据用户 id 查询其账户信息 */
    @Select("select id, user_id, account_no, balance from account where user_id = #{userId}")
    List<Account> getAccountByUserId(Integer userId);

    /** 根据用户 id 修改账户余额 */
    @Update("update account set balance = #{balance} where user_id = #{userId}")
    int updateBalanceByUserId(@Param("userId") Integer userId, @Param("balance") BigDecimal balance);

    /** 开通新账户 */
    @Insert("insert into account (user_id, account_no, balance) values (#{userId}, #{accountNo}, #{balance})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insertAccount(Account account);

    /** 根据用户 id 注销（删除）账户 */
    @Delete("delete from account where user_id = #{userId}")
    int deleteAccountByUserId(Integer userId);
}
