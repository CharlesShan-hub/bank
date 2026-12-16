package com.lab.util;

import lombok.Data;

/**
 * 统一响应结果类：所有接口返回 {code, message, data}
 * 前端 axios 拦截器根据 code 判断是否成功
 */
@Data
public class Result {

    /** 200 成功，500 业务失败，401 未登录 */
    private int code;
    private String message;
    private Object data;

    public static Result ok() {
        return ok(null);
    }

    public static Result ok(Object data) {
        Result result = new Result();
        result.setCode(200);
        result.setMessage("success");
        result.setData(data);
        return result;
    }

    public static Result error(String message) {
        Result result = new Result();
        result.setCode(500);
        result.setMessage(message);
        return result;
    }

    public static Result unauthorized() {
        Result result = new Result();
        result.setCode(401);
        result.setMessage("未登录或登录已过期");
        return result;
    }
}
