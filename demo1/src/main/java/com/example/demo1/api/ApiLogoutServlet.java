package com.example.demo1.api;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

/**
 * 退出接口：销毁 Session，并顺手清掉"记住用户名"的 Cookie。
 *
 * 请求：POST api/logout
 * 返回：200 {"success":true}
 *
 * 注意只清 Session、不清记住用户名的 Cookie 也可以，
 * 但清了更符合直觉——点了退出，登录页不该还回填着上一次的账号。
 * 如果你想保留回填，把 clearCookie 那段删掉即可。
 */
@WebServlet("/api/logout")
public class ApiLogoutServlet extends HttpServlet {

    private static final String COOKIE_NAME = "loginform.todo.username";

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {

        resp.setContentType("application/json;charset=UTF-8");
        resp.setHeader("Cache-Control", "no-store");

        HttpSession session = req.getSession(false);
        if (session != null) {
            session.invalidate();
        }

        Cookie cookie = new Cookie(COOKIE_NAME, "");
        cookie.setMaxAge(0);
        cookie.setPath(req.getContextPath() + "/");
        cookie.setHttpOnly(true);
        resp.addCookie(cookie);

        resp.getWriter().write("{\"success\":true}");
    }
}
