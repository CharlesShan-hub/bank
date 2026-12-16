package com.lab.servlet;

import com.lab.dto.JoinDto;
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
 * 报名活动（组员4）：POST /api/sign/join，请求体 {activityId}
 * 报名人是当前登录用户（从 Session 取，不信任前端传值）
 */
@WebServlet("/api/sign/join")
public class SignJoinServlet extends HttpServlet {

    private final SignService service = new SignService();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        JoinDto dto = JsonUtil.parse(request, JoinDto.class);
        User loginUser = (User) request.getSession().getAttribute("loginUser");
        String error = service.join(loginUser.getId(), dto.getActivityId());
        if (error != null) {
            JsonUtil.write(response, Result.error(error));
            return;
        }
        JsonUtil.write(response, Result.ok());
    }
}
