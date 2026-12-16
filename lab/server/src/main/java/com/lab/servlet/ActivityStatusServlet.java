package com.lab.servlet;

import com.lab.dto.StatusDto;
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
 * 活动上架 / 下架（组员3）：POST /api/activity/status
 */
@WebServlet("/api/activity/status")
public class ActivityStatusServlet extends HttpServlet {

    private final ActivityService service = new ActivityService();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        StatusDto dto = JsonUtil.parse(request, StatusDto.class);
        service.changeStatus(dto.getId(), dto.getStatus());
        JsonUtil.write(response, Result.ok());
    }
}
