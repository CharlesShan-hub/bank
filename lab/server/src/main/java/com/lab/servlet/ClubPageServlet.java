package com.lab.servlet;

import com.lab.service.ClubService;
import com.lab.util.JsonUtil;
import com.lab.util.Result;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * 社团分页条件查询（组员2）：GET /api/club/page?name=&pageNum=&pageSize=
 */
@WebServlet("/api/club/page")
public class ClubPageServlet extends HttpServlet {

    private final ClubService service = new ClubService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // 浏览器传来的参数都是字符串，数字参数要用 Integer.parseInt 转换
        String name = request.getParameter("name");
        int pageNum = Integer.parseInt(request.getParameter("pageNum"));
        int pageSize = Integer.parseInt(request.getParameter("pageSize"));
        JsonUtil.write(response, Result.ok(service.page(name, pageNum, pageSize)));
    }
}
