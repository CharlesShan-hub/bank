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
import java.io.IOException;

/**
 * 注册接口（组员1）：用户名查重后写入数据库
 */
@WebServlet("/api/register")
public class RegisterServlet extends HttpServlet {

    private final UserService service = new UserService();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        User param = JsonUtil.parse(request, User.class);
        String error = service.register(param);
        if (error != null) {
            JsonUtil.write(response, Result.error(error));
            return;
        }
        JsonUtil.write(response, Result.ok());
    }
}
