package com.lab.dao;

import com.lab.entity.Activity;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 活动表数据访问接口（组员3：社团活动发布模块）
 */
public interface ActivityDao {

    /** 条件分页查询（标题模糊 + 按社团筛选，联查社团名称） */
    List<Activity> selectPage(@Param("title") String title,
                              @Param("clubId") Integer clubId,
                              @Param("offset") int offset,
                              @Param("size") int size);

    /** 条件查询总条数 */
    int selectCount(@Param("title") String title,
                    @Param("clubId") Integer clubId);

    /** 根据社团查询全部上架活动（学生端展示） */
    List<Activity> selectByClub(@Param("clubId") int clubId);

    /** 根据 id 查询活动（报名时校验存在性与上架状态） */
    Activity selectById(@Param("id") int id);

    /** 新增活动（发布） */
    int insert(Activity activity);

    /** 修改活动 */
    int update(Activity activity);

    /** 上架 / 下架 */
    int updateStatus(@Param("id") int id, @Param("status") int status);

    /** 根据社团批量删除活动（删除社团时清理关联数据） */
    int deleteByClubIds(@Param("clubIds") List<Integer> clubIds);
}
