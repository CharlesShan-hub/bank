package com.bank.dao;

import com.bank.entity.Account;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

/**
 * 要求2~5：账户数据访问接口
 * 注解方式：SQL 直接写在每个方法的注解里，不依赖 XML 中的 SQL 语句
 */
public interface AccountDao {

    /** 要求2(2)：根据用户 id 查询账户，@Select 注解指定 SQL 语句 */
    @Select("select * from bank_account where user_id = #{userId}")
    Account getAccountByUserId(Integer userId);

    /** 要求3(2)：根据用户 id 修改余额，多参数用 @Param 逐个命名 */
    @Update("update bank_account set balance = #{balance} where user_id = #{userId}")
    int updateBalanceByUserId(@Param("userId") Integer userId, @Param("balance") Double balance);

    /** 要求4(2)：开通新账户，@Insert 指定 SQL；@Options 让自增主键回填到 account.id */
    @Insert("insert into bank_account (user_id, balance) values (#{userId}, #{balance})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insertAccount(Account account);

    /** 要求5(2)：根据用户 id 注销账户，@Delete 注解指定 SQL 语句 */
    @Delete("delete from bank_account where user_id = #{userId}")
    int deleteAccountByUserId(Integer userId);
}
