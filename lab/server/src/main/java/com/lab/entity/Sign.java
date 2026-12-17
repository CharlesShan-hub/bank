package com.lab.entity;

import lombok.Data;

/**
 * 报名记录实体（中间表）：维护 user 与 activity 的多对多关系
 */
@Data
public class Sign {

    /** 主键，自增 */
    private Integer id;
    /** 报名用户的 id（关联 user 表） */
    private Integer userId;
    /** 报名的活动 id（关联 activity 表） */
    private Integer activityId;
    /** 报名时间 */
    private String signTime;
}
