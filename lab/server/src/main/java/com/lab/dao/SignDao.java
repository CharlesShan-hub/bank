package com.lab.dao;

import com.lab.entity.Activity;
import com.lab.entity.Sign;
import com.lab.entity.User;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 报名中间表数据访问接口（组员4：活动报名模块，多对多）
 */
public interface SignDao {

    /** 新增报名记录 */
    int insert(Sign sign);

    /** 取消报名（删除一条中间表记录） */
    int deleteByUserAndActivity(@Param("userId") int userId,
                                @Param("activityId") int activityId);

    /** 多对多查询一：活动 -> 所有报名的用户 */
    List<User> selectUsersByActivityId(@Param("activityId") int activityId);

    /** 多对多查询二：用户 -> 所有报名的活动 */
    List<Activity> selectActivitiesByUserId(@Param("userId") int userId);

    /** 查重：是否已经报过名 */
    int selectExists(@Param("userId") int userId,
                     @Param("activityId") int activityId);

    /** 删除社团时清理其全部活动的报名记录（子查询按社团定位活动） */
    int deleteByClubIds(@Param("clubIds") List<Integer> clubIds);
}
