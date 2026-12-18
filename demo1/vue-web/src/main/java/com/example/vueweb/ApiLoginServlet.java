package com.example.vueweb;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

/**
 * 登录接口：前端用 axios 提交表单，后端只返回 JSON，不做任何页面跳转。
 *
 * 请求：POST api/login
 * 参数：username、password、remember（值为 "true" / "false"）
 * 成功：200 {"success":true,"username":"admin"}
 * 失败：401 {"success":false,"message":"用户名或密码错误"}
 */
@WebServlet("/api/login")
public class ApiLoginServlet extends HttpServlet {

    /** 演示账号，和原项目保持一致 */
    private static final String DEMO_USERNAME = "admin";
    private static final String DEMO_PASSWORD = "123456";

    /** Cookie 名：保存上次登录的用户名 */
    private static final String COOKIE_NAME = "loginform_username";

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");
        resp.setContentType("application/json;charset=UTF-8");
        resp.setHeader("Cache-Control", "no-store");

        String username = req.getParameter("username");
        String password = req.getParameter("password");
        String remember = req.getParameter("remember");

        boolean valid = DEMO_USERNAME.equals(username) && DEMO_PASSWORD.equals(password);

        if (!valid) {
            resp.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            resp.getWriter().write("{\"success\":false,\"message\":\"用户名或密码错误\"}");
            return;
        }

        // 登录状态只放在 Session 里，前端拿不到，也就没法伪造
        HttpSession session = req.getSession();
        req.changeSessionId();
        session.setAttribute("loginform.user", username);
        session.setMaxInactiveInterval(30 * 60);

        // 注意：URLSearchParams 会把布尔值序列化成字符串 "true" / "false"
        boolean rememberMe = "true".equals(remember);

        Cookie cookie = new Cookie(COOKIE_NAME, "");
        cookie.setMaxAge(0);
        // 路径必须覆盖整个应用，否则 /api/xxx 的请求不会带上这个 Cookie
        cookie.setPath(req.getContextPath() + "/");
        cookie.setHttpOnly(true);

        if (rememberMe) {
            cookie.setValue(URLEncoder.encode(username, StandardCharsets.UTF_8));
            cookie.setMaxAge(7 * 24 * 60 * 60);
        }
        resp.addCookie(cookie);

        resp.getWriter().write("{\"success\":true,\"username\":\"" + JSON.escape(username) + "\"}");
    }
}
