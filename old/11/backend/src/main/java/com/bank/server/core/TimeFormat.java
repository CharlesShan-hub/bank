package com.bank.server.core;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * 时间格式化工具：接口统一返回 yyyy-MM-dd HH:mm:ss，与前端表格展示格式一致
 */
public final class TimeFormat {

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private TimeFormat() {
    }

    public static String of(LocalDateTime time) {
        return time == null ? null : time.format(FORMATTER);
    }
}
