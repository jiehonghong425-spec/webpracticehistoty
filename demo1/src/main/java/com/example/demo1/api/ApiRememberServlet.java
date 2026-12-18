package com.example.demo1.api;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;

/**
 * 读取上次记住的用户名，供登录页回填。
 *
 * 请求：GET api/remember-username
 * 返回：纯文本（不是 JSON），配合 axios 的 responseType:'text' 直接赋值给输入框
 *
 * 没有 Cookie 时返回 200 + 空字符串，而不是 404/401：
 * 首次访问属于正常情况，不该让前端冒出错误提示。
 */
@WebServlet("/api/remember-username")
public class ApiRememberServlet extends HttpServlet {

    private static final String COOKIE_NAME = "loginform.todo.username";

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {

        String username = "";

        Cookie[] cookies = req.getCookies();
        if (cookies != null) {
            for (Cookie cookie : cookies) {
                if (COOKIE_NAME.equals(cookie.getName())) {
                    try {
                        username = URLDecoder.decode(cookie.getValue(), StandardCharsets.UTF_8);
                    } catch (IllegalArgumentException ignored) {
                        // Cookie 被手工改坏时当作没记住，不让请求整个失败
                        username = "";
                    }
                }
            }
        }

        resp.setHeader("Cache-Control", "no-store");
        resp.setContentType("text/plain;charset=UTF-8");
        resp.getWriter().write(username);
    }
}
