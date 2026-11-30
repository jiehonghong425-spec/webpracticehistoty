package com.example.demo1;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/loginform/todo/home")
public class HomeServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        // 未登录用户不允许进入首页，打回登录页
        HttpSession session = req.getSession(false);/* TODO 1：只获取已有Session，不创建 */;
        User user = null;
        if (session != null) {
            user = (User) session.getAttribute("loginform.todo.user");
            // TODO 2：从Session中取出User，键名loginform.todo.user
        }
        if (user == null) {
            resp.sendRedirect(req.getContextPath() + "/login.html");
            return;
        }

        resp.setContentType("text/html;charset=UTF-8");
        PrintWriter out = resp.getWriter();
        out.write("<!doctype html><html lang=\"zh-CN\"><head><meta charset=\"UTF-8\">");
        out.write("<title>博客首页</title>");
        out.write("<style>body{font:16px/1.8 'Microsoft YaHei',sans-serif;background:#f5f3ef;}");
        out.write(".card{max-width:640px;margin:60px auto;padding:32px;background:#fff;");
        out.write("border:1px solid #dfe5df;border-radius:10px;}");
        out.write("a{color:#236b58;}</style></head><body>");
        out.write("<div class=\"card\">");
        out.write("<h1>欢迎回来，" + user.getUsername() + "</h1>");
        out.write("<p>你已成功登录，这里是博客首页。Session 30 分钟无操作会自动失效。</p>");
        out.write("<p><a href=\"" + req.getContextPath() + "/loginform/todo/logout\">退出登录</a></p>");
        out.write("</div></body></html>");
    }
}
