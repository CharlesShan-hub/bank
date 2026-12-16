package com.lab.entity;

import lombok.Data;

import java.util.List;

/**
 * 社团实体：一对多关联 user（成员）、activity（活动）
 */
@Data
public class Club {

    private Integer id;
    private String name;
    private String intro;
    private String createTime;

    /** 一对多关联：该社团的全部成员（多表联查时填充） */
    private List<User> members;
}
