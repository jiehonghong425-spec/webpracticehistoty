package com.jiehiong.blog.servlet;

import com.jiehiong.blog.entity.User;
import com.jiehiong.blog.util.Constants;
import com.jiehiong.blog.util.JsonUtils;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

/**
 * 当前登录用户接口：GET /api/current-user。
 * 用于前端导航显示用户名，未登录时返回空用户名。
 */
@WebServlet("/api/current-user")
public class CurrentUserServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("application/json;charset=UTF-8");
        resp.setHeader("Cache-Control", "no-store");

        Object value = null;
        if (req.getSession(false) != null) {
            value = req.getSession(false).getAttribute(Constants.SESSION_USER);
        }

        if (value instanceof User user) {
            resp.getWriter().write("{\"success\":true,\"username\":\""
                    + JsonUtils.escape(user.getUsername()) + "\"}");
        } else {
            resp.getWriter().write("{\"success\":false,\"username\":\"\"}");
        }
    }
}
