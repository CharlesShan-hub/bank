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
 * 一对多查询（组员2）：GET /api/club/members?clubId=1
 * 查询社团并带出该社团全部成员（collection 映射）
 */
@WebServlet("/api/club/members")
public class ClubMembersServlet extends HttpServlet {

    private final ClubService service = new ClubService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int clubId = Integer.parseInt(request.getParameter("clubId"));
        JsonUtil.write(response, Result.ok(service.members(clubId)));
    }
}
