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
 * 全部社团列表（组员2）：GET /api/club/list，前端下拉框用
 */
@WebServlet("/api/club/list")
public class ClubListServlet extends HttpServlet {

    private final ClubService service = new ClubService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        JsonUtil.write(response, Result.ok(service.list()));
    }
}
