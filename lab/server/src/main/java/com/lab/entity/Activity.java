package com.lab.entity;

import lombok.Data;

/**
 * 活动实体：一对多关联 club（一个社团发起多个活动）
 */
@Data
public class Activity {

    private Integer id;
    private Integer clubId;
    /** 发起社团名称（联查 club 表的辅助字段） */
    private String clubName;
    private String title;
    private String content;
    private String activityTime;
    private String location;
    /** 1 上架，0 下架 */
    private Integer status;
    private String createTime;
}
