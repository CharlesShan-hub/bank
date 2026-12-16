package com.lab.servlet;

import com.lab.entity.User;
import com.lab.service.UserService;
import com.lab.util.JsonUtil;
import com.lab.util.Result;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

/**
 * 登录接口（组员1）：验证成功后把用户存入 Session
 */
@WebServlet("/api/login")
public class LoginServlet extends HttpServlet {

    private final UserService service = new UserService();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // 前端传来的 JSON：{username, password}
        User param = JsonUtil.parse(request, User.class);
        User user = service.login(param.getUsername(), param.getPassword());

        if (user == null) {
            JsonUtil.write(response, Result.error("用户名或密码错误"));
            return;
        }

        // 登录成功：用户信息写入 Session，之后过滤器靠它放行
        HttpSession session = request.getSession();
        session.setAttribute("loginUser", user);
        JsonUtil.write(response, Result.ok(user));
    }
}
