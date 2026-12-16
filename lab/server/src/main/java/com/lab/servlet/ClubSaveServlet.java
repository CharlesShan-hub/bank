package com.lab.servlet;

import com.lab.entity.Club;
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
 * 社团新增 / 修改（组员2）：POST /api/club/save
 */
@WebServlet("/api/club/save")
public class ClubSaveServlet extends HttpServlet {

    private final ClubService service = new ClubService();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Club club = JsonUtil.parse(request, Club.class);
        String error = service.save(club);
        if (error != null) {
            JsonUtil.write(response, Result.error(error));
            return;
        }
        JsonUtil.write(response, Result.ok());
    }
}
