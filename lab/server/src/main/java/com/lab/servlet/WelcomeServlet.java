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
 * 经典 JSP 欢迎页入口（组员1）：请求转发到 welcome.jsp
 * 演示 Java Web 的请求转发 + JSP + JSTL 组合
 */
@WebServlet("/welcome")
public class WelcomeServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setAttribute("loginUser", request.getSession().getAttribute("loginUser"));
        request.getRequestDispatcher("/welcome.jsp").forward(request, response);
    }
}
