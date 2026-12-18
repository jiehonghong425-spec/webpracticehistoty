package com.jiehiong.blog.servlet;

import com.jiehiong.blog.entity.User;
import com.jiehiong.blog.service.LoginService;
import com.jiehiong.blog.util.Constants;
import com.jiehiong.blog.util.JsonUtils;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

/**
 * 登录接口：POST /api/login。
 * 后端只返回 JSON，不做页面跳转，跳转由前端 Vue 决定。
 */
@WebServlet("/api/login")
public class LoginServlet extends HttpServlet {

    private final LoginService loginService = new LoginService();


    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setContentType("application/json;charset=UTF-8");
        resp.setHeader("Cache-Control", "no-store");

        String username = req.getParameter("username");
        String password = req.getParameter("password");

        if (username == null || username.isBlank() || password == null || password.isEmpty()) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            resp.getWriter().write(JsonUtils.message(false, "用户名和密码不能为空"));
            return;
        }

        User user;
        try {
            user = loginService.login(username, password);
        } catch (Exception e) {
            e.printStackTrace();
            resp.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            resp.getWriter().write(JsonUtils.message(false, "数据库异常，请稍后再试"));
            return;
        }

        if (user == null) {
            resp.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            resp.getWriter().write(JsonUtils.message(false, "用户名或密码错误"));
            return;
        }

        // 登录成功：先创建 Session，再更换 SessionId 防会话固定，最后保存登录信息
        HttpSession session = req.getSession();
        req.changeSessionId();
        session.setAttribute(Constants.SESSION_USER, user);
        session.setMaxInactiveInterval(30 * 60);

        resp.getWriter().write("{\"success\":true,\"username\":\""
                + JsonUtils.escape(user.getUsername()) + "\"}");
    }
}
