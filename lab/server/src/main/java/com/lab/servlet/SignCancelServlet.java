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
 * 取消报名（组员4）：POST /api/sign/cancel，请求体 {activityId}
 */
@WebServlet("/api/sign/cancel")
public class SignCancelServlet extends HttpServlet {

    private final SignService service = new SignService();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        JoinDto dto = JsonUtil.parse(request, JoinDto.class);
        User loginUser = (User) request.getSession().getAttribute("loginUser");
        service.cancel(loginUser.getId(), dto.getActivityId());
        JsonUtil.write(response, Result.ok());
    }
}
