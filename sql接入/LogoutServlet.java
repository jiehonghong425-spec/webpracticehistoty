package com.example.demo1;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/loginform/todo/logout")
public class LogoutServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        // 只销毁 Session，清除服务端的登录状态
        HttpSession session = req.getSession(false);
        if (session != null) {
            session.invalidate();
        }

        // loginform_username 这个 Cookie 不再删除。
        // 它记的是"上次用过的用户名"这个偏好，不是登录凭证；
        // 退出登录后保留它，下次打开登录页才能自动填好用户名。
        resp.sendRedirect(req.getContextPath() + "/login.html");
    }

    // 表单用 POST 提交，转给 doGet 统一处理（否则会返回 405）
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        doGet(req, resp);
    }
}
