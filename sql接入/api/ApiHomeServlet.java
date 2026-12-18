package com.example.demo1.api;

import com.example.demo1.User;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

/**
 * 首页接口：只认 Session，不认前端传的任何参数。
 *
 * 请求：GET api/home
 * 已登录：200 {"success":true,"username":"admin"}
 * 未登录：401 {"success":false,"message":"未登录或登录已过期"}
 *
 * 这就是"门卫"：success.html 每次加载都先调它，
 * 拿不到 200 就说明没登录或已超时，前端直接跳回登录页。
 */
@WebServlet("/api/home")
public class ApiHomeServlet extends HttpServlet {

    private static final String SESSION_KEY = "loginform.todo.user";

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {

        resp.setContentType("application/json;charset=UTF-8");
        resp.setHeader("Cache-Control", "no-store");

        // false：没有 Session 就不要新建，避免给未登录用户凭空造一个
        HttpSession session = req.getSession(false);
        Object value = (session == null) ? null : session.getAttribute(SESSION_KEY);

        if (!(value instanceof User user)) {
            resp.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            resp.getWriter().write("{\"success\":false,\"message\":\"未登录或登录已过期\"}");
            return;
        }

        resp.getWriter().write("{\"success\":true,\"username\":\""
                + JSON.escape(user.getUsername()) + "\"}");
    }
}
