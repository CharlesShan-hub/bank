package com.lab.service;

import com.lab.dao.ActivityDao;
import com.lab.entity.Activity;
import com.lab.util.MyBatisUtils;
import org.apache.ibatis.session.SqlSession;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 活动业务逻辑（组员3：社团活动发布模块）
 */
public class ActivityService {

    /**
     * 条件分页查询（标题模糊 + 按社团筛选）：返回 {total, list}
     */
    public Map<String, Object> page(String title, Integer clubId, int pageNum, int pageSize) {
        try (SqlSession session = MyBatisUtils.openSession()) {
            ActivityDao dao = session.getMapper(ActivityDao.class);
            int total = dao.selectCount(title, clubId);
            List<Activity> list = dao.selectPage(title, clubId, (pageNum - 1) * pageSize, pageSize);
            Map<String, Object> result = new HashMap<>();
            result.put("total", total);
            result.put("list", list);
            return result;
        }
    }

    /** 新增 / 修改活动：id 为空是发布，否则修改 */
    public String save(Activity activity) {
        try (SqlSession session = MyBatisUtils.openSession()) {
            ActivityDao dao = session.getMapper(ActivityDao.class);
            if (activity.getId() == null) {
                dao.insert(activity);
            } else {
                dao.update(activity);
            }
            session.commit();
            return null;
        }
    }

    /** 上架 / 下架 */
    public void changeStatus(int id, int status) {
        try (SqlSession session = MyBatisUtils.openSession()) {
            session.getMapper(ActivityDao.class).updateStatus(id, status);
            session.commit();
        }
    }
}
