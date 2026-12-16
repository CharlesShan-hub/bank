package com.lab.entity;

import lombok.Data;

/**
 * 报名记录实体（中间表）：维护 user 与 activity 的多对多关系
 */
@Data
public class Sign {

    private Integer id;
    private Integer userId;
    private Integer activityId;
    private String signTime;
}
