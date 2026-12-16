package com.lab.servlet;

import com.lab.util.JsonUtil;
import com.lab.util.Result;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * 查询当前登录用户（组员1）：前端刷新页面后用它恢复登录状态
 */
@WebServlet("/api/user/current")
public class CurrentUserServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        JsonUtil.write(response, Result.ok(request.getSession().getAttribute("loginUser")));
    }
}
