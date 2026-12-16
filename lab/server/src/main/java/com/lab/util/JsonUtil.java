package com.lab.util;

import com.fasterxml.jackson.databind.ObjectMapper;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.text.SimpleDateFormat;

/**
 * JSON 工具类：请求体 JSON -> Java 对象，Java 对象 -> 响应 JSON
 * Vue 前端传来的参数和返回给前端的数据都走这里
 */
public class JsonUtil {

    private static final ObjectMapper MAPPER = new ObjectMapper();

    static {
        // 日期统一格式化为 yyyy-MM-dd HH:mm，方便前端展示
        MAPPER.setDateFormat(new SimpleDateFormat("yyyy-MM-dd HH:mm"));
    }

    /** 把请求体里的 JSON 解析成指定类型的对象（POST 请求用） */
    public static <T> T parse(HttpServletRequest request, Class<T> cls) {
        try {
            return MAPPER.readValue(request.getInputStream(), cls);
        } catch (Exception e) {
            throw new RuntimeException("请求参数解析失败", e);
        }
    }

    /** 把 Result 对象写成 JSON 返回给前端 */
    public static void write(HttpServletResponse response, Result result) {
        try {
            response.setContentType("application/json;charset=utf-8");
            MAPPER.writeValue(response.getWriter(), result);
        } catch (Exception e) {
            throw new RuntimeException("响应写出失败", e);
        }
    }
}
