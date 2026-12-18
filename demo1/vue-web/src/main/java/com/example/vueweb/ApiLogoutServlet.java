package com.example.vueweb;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

/**
 * 退出登录：销毁 Session，返回 JSON，由前端决定跳哪一页。
 *
 * 请求：POST api/logout（GET 也接受，方便直接在浏览器地址栏测试）
 * 返回：200 {"success":true}
 *
 * 注意：这里刻意不删 loginform_username 这个 Cookie。
 * 它存的是"上次登录的用户名"，不是登录凭证，退出后仍应保留在登录页回填。
 */
@WebServlet("/api/logout")
public class ApiLogoutServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        logout(req, resp);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        logout(req, resp);
    }

    private void logout(HttpServletRequest req, HttpServletResponse resp) throws IOException {

        resp.setContentType("application/json;charset=UTF-8");
        resp.setHeader("Cache-Control", "no-store");

        HttpSession session = req.getSession(false);
        if (session != null) {
            session.invalidate();
        }

        resp.getWriter().write("{\"success\":true}");
    }
}
