package com.lab.filter;

import com.lab.util.JsonUtil;
import com.lab.util.Result;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * 登录过滤器（组员1 核心：权限拦截）
 * 拦截全部 /api/* 接口，未登录返回 401；
 * 前端 axios 拦截器收到 401 会自动跳回登录页
 */
@WebFilter(urlPatterns = "/api/*")
public class BForceLoginFilter implements Filter {

    @Override
    public void doFilter(ServletRequest req, ServletResponse resp, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest request = (HttpServletRequest) req;
        HttpServletResponse response = (HttpServletResponse) resp;

        // 请求路径去掉上下文前缀，如 /api/login
        String path = request.getRequestURI().substring(request.getContextPath().length());

        // 登录、注册两个接口放行，其余都要登录后才能访问
        if ("/api/login".equals(path) || "/api/register".equals(path)) {
            chain.doFilter(req, resp);
            return;
        }

        // 从 Session 中取登录用户，没有说明未登录
        Object loginUser = request.getSession().getAttribute("loginUser");
        if (loginUser == null) {
            response.setStatus(401);
            JsonUtil.write(response, Result.unauthorized());
            return;
        }

        chain.doFilter(req, resp);
    }
}
