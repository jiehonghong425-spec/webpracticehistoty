package com.example.demo1;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

public class LifeCycle extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // 必须在第一次 getParameter 之前设置，否则中文会乱码
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        // 1. 接收前端提交的参数
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String[] columns = request.getParameterValues("column");

        // 2. 控制台打印（方便在 IDEA 控制台看请求过程）
        System.out.println("=== 收到一次请求 ===");
        System.out.println("method: " + request.getMethod());
        System.out.println("url: " + request.getRequestURL());
        System.out.println("servletPath: " + request.getServletPath());
        System.out.println("uri: " + request.getRequestURI());
        System.out.println("queryString: " + request.getQueryString());
        System.out.println("protocol: " + request.getProtocol());
        System.out.println("username: " + username);
        System.out.println("password: " + password);


    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // 表单用 method="post" 提交，交给 doGet 统一处理
        doGet(request, response);
    }

    @Override
    public void init(ServletConfig config) throws ServletException {
        super.init(config);
        System.out.println("init");
    }

    @Override
    public void destroy() {
        super.destroy();
        System.out.println("destroy");
    }




}
