package com.example.demo1;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import jakarta.servlet.ServletException;
import java.io.IOException;

import java.net.URLEncoder;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;

@WebServlet("/loginform/todo/remember-username")
public class RememberUsernameServlet extends HttpServlet {
    // 登录页请求这个地址，获取上次记住的用户名
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String username = "";
        // 读取请求携带的 Cookie 数组
        Cookie[] cookies = req.getCookies();
        if (cookies != null) {
            for (Cookie cookie : cookies) {
                if ("loginform_username".equals(cookie.getName())) {
                    try {
                        username = URLDecoder.decode(cookie.getValue(), StandardCharsets.UTF_8);
                    } catch (IllegalArgumentException ignored) {
                        username = ""; // 忽略格式错误的 Cookie
                    }
                }
            }
        }
        resp.setHeader("Cache-Control", "no-store");
        resp.setContentType("text/plain;charset=UTF-8");
        resp.getWriter().write(username);
    }

    // 只接受登录校验成功后的转发；保存的是用户名，不是登录凭证
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        if (req.getDispatcherType() != jakarta.servlet.DispatcherType.FORWARD) {
            resp.sendError(400);
            return;
        }

        // false：不新建 Session，没有就返回 null
        HttpSession session = req.getSession(false);

        User user = null;
        if (session != null) {
            user = (User) session.getAttribute("loginform.todo.user");
        }
        if (user == null) {
            resp.sendError(401);
            return;
        }

        // 先建一个值为空的 Cookie，默认按“立即删除”处理
        Cookie cookie = new Cookie("loginform_username", "");
        cookie.setMaxAge(0);

        // 勾选“记住用户名”时，复选框值为 "on"，未勾选为 null
        if ("on".equals(req.getAttribute("remember"))) {
            String username = user.getUsername();
            String encodedUsername = URLEncoder.encode(username, StandardCharsets.UTF_8);
            cookie.setValue(encodedUsername);
            cookie.setMaxAge(7 * 24 * 60 * 60); // 7 天，单位秒
        }

        // 限定 Cookie 生效路径
        cookie.setPath(req.getContextPath() + "/loginform/todo");
        cookie.setHttpOnly(true);

        // 通过响应把 Cookie 发给浏览器
        resp.addCookie(cookie);

        // 调试输出：登录时盯住 IDEA 控制台，确认 Cookie 到底写了什么
        System.out.println("=== remember-username 被调用 ===");
        System.out.println("remember 参数: " + req.getAttribute("remember"));
        System.out.println("Cookie: " + cookie.getName() + "=" + cookie.getValue()
                + ", maxAge=" + cookie.getMaxAge() + "秒, path=" + cookie.getPath());

        resp.setHeader("Cache-Control", "no-store");

        // 登录成功：重定向到 success.html（Servlet 跳转 html，属实验要求的 sendRedirect 场景）
        // 静态页面读不到 Session，所以用户名用 ?user= 带过去，由页面里的 JS 填入
        String target = req.getContextPath() + "/success.html";
        String loggedName = user.getUsername();
        if (loggedName != null && !loggedName.isEmpty()) {
            target += "?user=" + URLEncoder.encode(loggedName, StandardCharsets.UTF_8);
        }
        resp.sendRedirect(target);
    }
}
