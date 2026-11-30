package com.example.demo1;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import jakarta.servlet.ServletException;
import java.io.IOException;

@WebServlet("/loginform/todo/login")
public class LoginServletTodo extends HttpServlet {
    // 只获取参数、封装 User
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException, ServletException {
        req.setCharacterEncoding("UTF-8");

        // 获取 username 参数
        String username = req.getParameter("username");
        // 获取 password 参数
        String password = req.getParameter("password");
        // 获取复选框参数：勾选时为 "on"，未勾选为 null
        String remember = req.getParameter("remember");

        User user = new User(username, password);

        // 把 user 保存到 request，键名 submittedUser
        req.setAttribute("submittedUser", user);
        // 把 remember 保存到 request，键名 remember
        req.setAttribute("remember", remember);
        // 转发到处理登录的 Servlet
        req.getRequestDispatcher("/loginform/todo/process-login").forward(req, resp);
    }
}
