package com.lab.servlet;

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
 * 多对多查询一（组员4）：GET /api/sign/byActivity?activityId=1
 * 查询活动 -> 全部报名的用户
 */
@WebServlet("/api/sign/byActivity")
public class SignByActivityServlet extends HttpServlet {

    private final SignService service = new SignService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int activityId = Integer.parseInt(request.getParameter("activityId"));
        JsonUtil.write(response, Result.ok(service.usersByActivity(activityId)));
    }
}
