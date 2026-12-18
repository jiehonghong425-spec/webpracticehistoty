package com.example.demo1.api;

import com.example.demo1.User;
import com.example.demo1.UserDao;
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
 * 登录接口（Vue 版）：前端用 axios 提交，后端只返回 JSON，不做任何页面跳转。
 *
 * 请求：POST api/login
 * 参数：username、password、remember（"true" / "false"）
 * 成功：200 {"success":true,"username":"admin"}
 * 失败：401 {"success":false,"message":"用户名或密码错误"}
 *
 * 和原来的 LoginServletTodo + LoginProcessServlet 的区别：
 * 那两个是老式表单提交，登录成功由服务器 sendRedirect 跳页面；
 * 这里服务器只回数据，跳不跳、跳哪里由页面里的 Vue 决定。
 */
@WebServlet("/api/login")
public class ApiLoginServlet extends HttpServlet {

    /** 记住用户名的 Cookie 名，和登录页回填接口共用 */
    private static final String COOKIE_NAME = "loginform.todo.username";

    /** 登录状态存在 Session 里的键，沿用实验8 的名字，老 Servlet 也认 */
    private static final String SESSION_KEY = "loginform.todo.user";

    /** 无状态，可以安全地被多个请求线程共享 */
    private final UserDao userDao = new UserDao();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {

        // 请求体是表单编码，必须先设编码，否则中文用户名会乱码
        req.setCharacterEncoding("UTF-8");
        resp.setContentType("application/json;charset=UTF-8");
        resp.setHeader("Cache-Control", "no-store");

        String username = req.getParameter("username");
        String password = req.getParameter("password");
        String remember = req.getParameter("remember");

        // 1. 先做非空校验：空值不必查库
        if (username == null || username.isBlank() || password == null || password.isEmpty()) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            resp.getWriter().write("{\"success\":false,\"message\":\"用户名和密码不能为空\"}");
            return;
        }

        // 2. 到 user 表里比对（实验9 的接入点：原来这里写死的 admin/123456 已删除）
        User user;
        try {
            user = userDao.findByNameAndPass(username.trim(), password);
        } catch (Exception e) {
            // 数据库连不上、表不存在都会走到这里，日志留给控制台，前端只看到通用提示
            e.printStackTrace();
            resp.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            resp.getWriter().write("{\"success\":false,\"message\":\"数据库异常，请稍后再试\"}");
            return;
        }

        // 3. 查不到就是用户名或密码错；不区分"用户不存在"和"密码错"，避免泄露账号是否存在
        if (user == null) {
            resp.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            resp.getWriter().write("{\"success\":false,\"message\":\"用户名或密码错误\"}");
            return;
        }

        // 4. 登录状态只放 Session，前端拿不到，也就没法伪造
        HttpSession session = req.getSession();
        req.changeSessionId();          // 防会话固定攻击：登录成功后换一个新的 SessionID
        session.setAttribute(SESSION_KEY, user);
        session.setMaxInactiveInterval(30 * 60);

        // 5. 记住用户名：URLSearchParams 把布尔值序列化成字符串 "true" / "false"
        boolean rememberMe = "true".equals(remember);

        Cookie cookie = new Cookie(COOKIE_NAME, "");
        cookie.setMaxAge(0);            // 先按"删除"处理，勾选时才重新发一个长期 Cookie
        cookie.setPath(req.getContextPath() + "/");   // 路径要覆盖整个应用，/api/xxx 才带得上
        cookie.setHttpOnly(true);
        if (rememberMe) {
            cookie.setValue(URLEncoder.encode(user.getUsername(), StandardCharsets.UTF_8));
            cookie.setMaxAge(7 * 24 * 60 * 60);
        }
        resp.addCookie(cookie);

        resp.getWriter().write("{\"success\":true,\"username\":\""
                + JSON.escape(user.getUsername()) + "\"}");
    }
}
