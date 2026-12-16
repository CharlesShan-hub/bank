package com.lab.dto;

import lombok.Data;

/** 请求体：活动上架 / 下架 */
@Data
public class StatusDto {
    private Integer id;
    private Integer status;
}
