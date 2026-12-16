package com.lab.servlet;

import com.lab.service.ActivityService;
import com.lab.util.JsonUtil;
import com.lab.util.Result;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * 活动分页条件查询（组员3）：GET /api/activity/page?title=&clubId=&pageNum=&pageSize=
 */
@WebServlet("/api/activity/page")
public class ActivityPageServlet extends HttpServlet {

    private final ActivityService service = new ActivityService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String title = request.getParameter("title");
        String clubIdStr = request.getParameter("clubId");
        Integer clubId = (clubIdStr == null || clubIdStr.isEmpty()) ? null : Integer.valueOf(clubIdStr);
        int pageNum = Integer.parseInt(request.getParameter("pageNum"));
        int pageSize = Integer.parseInt(request.getParameter("pageSize"));
        JsonUtil.write(response, Result.ok(service.page(title, clubId, pageNum, pageSize)));
    }
}
