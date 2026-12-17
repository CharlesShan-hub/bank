package com.lab.entity;

import lombok.Data;

/**
 * 活动实体：一对多关联 club（一个社团发起多个活动）
 */
@Data
public class Activity {

    /** 主键，自增 */
    private Integer id;
    /** 发起社团的 id（外键关联 club 表） */
    private Integer clubId;
    /** 发起社团名称（联查 club 表的辅助字段） */
    private String clubName;
    /** 活动标题 */
    private String title;
    /** 活动内容介绍 */
    private String content;
    /** 活动举办时间 */
    private String activityTime;
    /** 活动地点 */
    private String location;
    /** 1 上架，0 下架 */
    private Integer status;
    private String createTime;
}
