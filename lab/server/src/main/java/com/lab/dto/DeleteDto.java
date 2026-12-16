package com.lab.dto;

import lombok.Data;

import java.util.List;

/** 请求体：批量删除时传 ids 数组 */
@Data
public class DeleteDto {
    private List<Integer> ids;
}
