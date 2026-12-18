package com.jiehiong.blog.servlet;

import com.jiehiong.blog.util.JsonUtils;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

/**
 * 退出登录接口：POST /api/logout，销毁当前 Session。
 */
@WebServlet("/api/logout")
public class LogoutServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("application/json;charset=UTF-8");
        resp.setHeader("Cache-Control", "no-store");

        if (req.getSession(false) != null) {
            req.getSession(false).invalidate();
        }

        resp.getWriter().write(JsonUtils.message(true, "已退出登录"));
    }
}
