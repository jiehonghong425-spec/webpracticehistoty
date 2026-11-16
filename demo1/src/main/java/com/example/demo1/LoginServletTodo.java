package com.example.demo1;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/api/login-todo")
public class LoginServletTodo extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/plain;charset=UTF-8");

        // 原生POST表单的字段由容器解析
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        // 复选框可勾选多项，用 getParameterValues 接收数组
        String[] columns = request.getParameterValues("column");

        PrintWriter out = response.getWriter();

        // 参数校验：用户名或密码为空时直接返回失败，不再继续处理
        if (username == null || username.isBlank() || password == null || password.isBlank()) {
            out.println("登录失败：用户名和密码不能为空");
            return;
        }

        out.println("模拟登录完成");
        out.println("用户名：" + username);
        out.println("密码字段：已收到");
        out.print("关注的栏目：");
        if (columns != null && columns.length > 0) {
            for (String item : columns) {
                out.print(item + "  ");
            }
        } else {
            out.print("没有选择任何栏目");
        }
        out.println();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // 登录接口只允许 POST，GET 请求返回 405
        resp.sendError(HttpServletResponse.SC_METHOD_NOT_ALLOWED, "请使用POST方式提交登录");
    }
}
