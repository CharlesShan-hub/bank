package com.lab.service;

import com.lab.dao.ActivityDao;
import com.lab.dao.SignDao;
import com.lab.entity.Activity;
import com.lab.entity.Sign;
import com.lab.entity.User;
import com.lab.util.MyBatisUtils;
import org.apache.ibatis.session.SqlSession;

import java.util.List;

/**
 * 报名业务逻辑（组员4：活动报名模块，多对多）
 */
public class SignService {

    /**
     * 报名活动：校验活动存在且上架、未重复报名
     */
    public String join(int userId, int activityId) {
        SqlSession session = MyBatisUtils.openSession();
        try {
            SignDao signDao = session.getMapper(SignDao.class);
            ActivityDao activityDao = session.getMapper(ActivityDao.class);

            Activity activity = activityDao.selectById(activityId);
            if (activity == null) {
                return "活动不存在";
            }
            if (activity.getStatus() == 0) {
                return "活动已下架，无法报名";
            }
            if (signDao.selectExists(userId, activityId) > 0) {
                return "请勿重复报名";
            }
            Sign sign = new Sign();
            sign.setUserId(userId);
            sign.setActivityId(activityId);
            signDao.insert(sign);
            session.commit();
            return null;
        } catch (Exception e) {
            session.rollback();
            throw e;
        } finally {
            session.close();
        }
    }

    /**
     * 取消报名
     */
    public void cancel(int userId, int activityId) {
        try (SqlSession session = MyBatisUtils.openSession()) {
            session.getMapper(SignDao.class).deleteByUserAndActivity(userId, activityId);
            session.commit();
        }
    }

    /**
     * 多对多查询一：活动 -> 全部报名用户
     */
    public List<User> usersByActivity(int activityId) {
        try (SqlSession session = MyBatisUtils.openSession()) {
            return session.getMapper(SignDao.class).selectUsersByActivityId(activityId);
        }
    }

    /**
     * 多对多查询二：用户 -> 已报名的全部活动
     */
    public List<Activity> activitiesByUser(int userId) {
        try (SqlSession session = MyBatisUtils.openSession()) {
            return session.getMapper(SignDao.class).selectActivitiesByUserId(userId);
        }
    }
}
