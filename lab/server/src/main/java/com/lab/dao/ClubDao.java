package com.lab.dao;

import com.lab.entity.Club;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 社团表数据访问接口（组员2：社团信息管理模块）
 */
public interface ClubDao {

    /** 条件分页查询（动态 SQL：社团名称模糊查询 + LIMIT 分页） */
    List<Club> selectPage(@Param("name") String name,
                          @Param("offset") int offset,
                          @Param("size") int size);

    /** 条件查询总条数（分页总数用） */
    int selectCount(@Param("name") String name);

    /** 查询全部社团（前端下拉框用） */
    List<Club> selectAll();

    /** 一对多查询：查社团并带出全部成员（collection 映射） */
    Club selectByIdWithMembers(@Param("id") int id);

    /** 新增社团 */
    int insert(Club club);

    /** 修改社团 */
    int update(Club club);

    /** 批量删除社团（动态 SQL：foreach） */
    int deleteByIds(@Param("ids") List<Integer> ids);
}
