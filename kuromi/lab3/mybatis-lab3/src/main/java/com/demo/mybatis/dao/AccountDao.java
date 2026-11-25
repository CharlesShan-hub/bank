package com.demo.mybatis.dao;

import com.demo.mybatis.entity.Account;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.math.BigDecimal;
import java.util.List;

/**
 * 账户数据访问接口（lab2，注解方式）。
 * <p>简单 SQL 直接用 @Select/@Update/@Insert/@Delete 注解书写，
 * 不再依赖 XML 映射文件。</p>
 */
public interface AccountDao {

    /** 查询某用户名下全部账户 */
    @Select("select id, user_id, account_no, balance from account where user_id = #{userId}")
    List<Account> getAccountByUserId(Integer userId);

    /** 调整某用户账户余额 */
    @Update("update account set balance = #{balance} where user_id = #{userId}")
    int updateBalanceByUserId(@Param("userId") Integer userId, @Param("balance") BigDecimal balance);

    /** 为用户开立新账户，回填自增主键 */
    @Insert("insert into account (user_id, account_no, balance) values (#{userId}, #{accountNo}, #{balance})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insertAccount(Account account);

    /** 删除某用户名下全部账户（注销） */
    @Delete("delete from account where user_id = #{userId}")
    int deleteAccountByUserId(Integer userId);
}
