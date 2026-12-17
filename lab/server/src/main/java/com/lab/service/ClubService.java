package com.lab.service;

import com.lab.dao.ActivityDao;
import com.lab.dao.ClubDao;
import com.lab.dao.SignDao;
import com.lab.dao.UserDao;
import com.lab.entity.Club;
import com.lab.util.MyBatisUtils;
import org.apache.ibatis.session.SqlSession;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 社团业务逻辑（组员2：社团信息管理模块）
 */
public class ClubService {

    /**
     * 条件分页查询：返回 {total 总条数, list 当前页数据}
     */
    public Map<String, Object> page(String name, int pageNum, int pageSize) {
        try (SqlSession session = MyBatisUtils.openSession()) {
            ClubDao dao = session.getMapper(ClubDao.class);
            int total = dao.selectCount(name);
            // 分页公式：第 1 页从第 0 条开始取，第 2 页从第 pageSize 条开始取……以此类推
            List<Club> list = dao.selectPage(name, (pageNum - 1) * pageSize, pageSize);
            Map<String, Object> result = new HashMap<>();
            result.put("total", total);
            result.put("list", list);
            return result;
        }
    }

    /** 全部社团（前端下拉框） */
    public List<Club> list() {
        try (SqlSession session = MyBatisUtils.openSession()) {
            return session.getMapper(ClubDao.class).selectAll();
        }
    }

    /**
     * 一对多查询：查社团并带出该社团全部成员
     */
    public Club members(int clubId) {
        try (SqlSession session = MyBatisUtils.openSession()) {
            return session.getMapper(ClubDao.class).selectByIdWithMembers(clubId);
        }
    }

    /** 新增 / 修改：id 为空是新增，否则修改 */
    public String save(Club club) {
        try (SqlSession session = MyBatisUtils.openSession()) {
            ClubDao dao = session.getMapper(ClubDao.class);
            if (club.getId() == null) {
                dao.insert(club);
            } else {
                dao.update(club);
            }
            session.commit();
            return null;
        }
    }

    /**
     * 批量删除社团（同一事务内清理全部关联数据，保证外键不冲突）：
     * 1. 删除相关报名记录  2. 删除相关活动  3. 清空成员归属  4. 删除社团
     */
    public void deleteByIds(List<Integer> ids) {
        SqlSession session = MyBatisUtils.openSession();
        try {
            SignDao signDao = session.getMapper(SignDao.class);
            ActivityDao activityDao = session.getMapper(ActivityDao.class);
            UserDao userDao = session.getMapper(UserDao.class);
            ClubDao clubDao = session.getMapper(ClubDao.class);

            signDao.deleteByClubIds(ids);
            activityDao.deleteByClubIds(ids);
            userDao.clearClubByClubIds(ids);
            clubDao.deleteByIds(ids);

            session.commit();
        } catch (Exception e) {
            session.rollback();
            throw e;
        } finally {
            session.close();
        }
    }
}
