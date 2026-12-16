package com.lab.servlet;

import com.lab.entity.User;
import com.lab.service.SignService;
import com.lab.util.JsonUtil;
import com.lab.util.Result;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * 多对多查询二（组员4）：GET /api/sign/my
 * 查询当前用户 -> 已报名的全部活动
 */
@WebServlet("/api/sign/my")
public class SignMyServlet extends HttpServlet {

    private final SignService service = new SignService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        User loginUser = (User) request.getSession().getAttribute("loginUser");
        JsonUtil.write(response, Result.ok(service.activitiesByUser(loginUser.getId())));
    }
}
