package org.acc.dao;

import org.acc.entity.Account;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

/**
 * 要求2~5：账户数据访问接口
 * 注解方式：SQL 直接写在每个方法的注解里
 */
public interface AccountDao {

    /** 要求2(2)：根据用户 id 查询账户，@Select 里用 as 别名完成列与属性的映射 */
    @Select("select id, user_id as userId, money from user_account where user_id = #{userId}")
    Account getAccountByUserId(Integer userId);

    /** 要求3(2)：根据用户 id 修改余额，多参数用 @Param 逐个命名 */
    @Update("update user_account set money = #{money} where user_id = #{userId}")
    int updateBalanceByUserId(@Param("userId") Integer userId, @Param("money") Double money);

    /** 要求4(2)：开通新账户，@Insert 注解指定 SQL 语句 */
    @Insert("insert into user_account (user_id, money) values (#{userId}, #{money})")
    int insertAccount(Account account);

    /** 要求5(2)：根据用户 id 注销账户，@Delete 注解指定 SQL 语句 */
    @Delete("delete from user_account where user_id = #{userId}")
    int deleteAccountByUserId(Integer userId);
}
