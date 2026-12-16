package com.lab.servlet;

import com.lab.dto.DeleteDto;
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
 * 社团批量删除（组员2）：POST /api/club/delete，请求体 {ids: [1,2,3]}
 * Service 层在同一事务内清理活动、报名、成员归属后删除社团
 */
@WebServlet("/api/club/delete")
public class ClubDeleteServlet extends HttpServlet {

    private final ClubService service = new ClubService();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        DeleteDto dto = JsonUtil.parse(request, DeleteDto.class);
        service.deleteByIds(dto.getIds());
        JsonUtil.write(response, Result.ok());
    }
}
