package com.lab.servlet;

import com.lab.entity.Activity;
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
 * 活动发布 / 修改（组员3）：POST /api/activity/save
 */
@WebServlet("/api/activity/save")
public class ActivitySaveServlet extends HttpServlet {

    private final ActivityService service = new ActivityService();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Activity activity = JsonUtil.parse(request, Activity.class);
        String error = service.save(activity);
        if (error != null) {
            JsonUtil.write(response, Result.error(error));
            return;
        }
        JsonUtil.write(response, Result.ok());
    }
}
