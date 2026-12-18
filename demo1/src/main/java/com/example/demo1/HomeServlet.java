package com.example.demo1;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

/**
 * 首页入口，充当"门卫"：
 * 未登录 → 打回 login.html
 * 已登录 → 重定向到 success.html，并把用户名带过去
 */
@WebServlet("/loginform/todo/home")
public class HomeServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        // 只获取已有 Session，不新建，避免给没登录的游客凭空建会话
        HttpSession session = req.getSession(false);

        User user = null;
        if (session != null) {
            user = (User) session.getAttribute("loginform.todo.user");
        }

        // 未登录：打回登录页
        if (user == null) {
            resp.sendRedirect(req.getContextPath() + "/login.html");
            return;
        }

        // 已登录：把请求交给 success.html 展示，用户名通过 URL 参数带过去
        // （success.html 是静态页，读不到 Session，只能这样传）
        String target = req.getContextPath() + "/success.html";
        String name = user.getUsername();
        if (name != null && !name.isEmpty()) {
            target += "?user=" + URLEncoder.encode(name, StandardCharsets.UTF_8);
        }
        resp.sendRedirect(target);
    }
}
