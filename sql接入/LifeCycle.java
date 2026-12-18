package com.example.demo1;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;


public class LifeCycle extends HttpServlet {

    // 用户表：key=用户名，value=密码。放在 ServletContext，所有用户共享；重启 Tomcat 清空。
    @Override
    public void init(ServletConfig config) throws ServletException {
        super.init(config);
        config.getServletContext().setAttribute("users", new ConcurrentHashMap<String, String>());
        // 注册用户数：原子整数，多人同时注册也不会算错；同样放在全局域
        config.getServletContext().setAttribute("userCount", new AtomicInteger(0));
        System.out.println("init");
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.sendRedirect(request.getContextPath() + "/name.html");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // 必须在第一次 getParameter 之前设置，否则中文会乱码
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        // 1. 接收前端提交的参数
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String[] columns = request.getParameterValues("column");
        String mode = request.getParameter("mode"); // login=点了登录，register=点了注册

        // 2. 控制台打印（方便在 IDEA 控制台看请求过程）
        System.out.println("=== 收到一次请求 ===");
        System.out.println("method: " + request.getMethod());
        System.out.println("uri: " + request.getRequestURI());
        System.out.println("username: " + username);
        System.out.println("password: " + password);
        System.out.println("mode: " + mode);

        // 3. 登录 或 注册
        boolean success = false;
        String message;

        if (username == null || username.trim().isEmpty() || password == null || password.isEmpty()) {
            message = "用户名和密码都不能为空";
        } else {
            username = username.trim();
            Map<String, String> users = usersOf(request);

            if ("register".equals(mode)) {
                // putIfAbsent：原子操作，只有一个线程能抢到
                String old = users.putIfAbsent(username, password);
                if (old == null) {
                    success = true;
                    message = "注册成功，请登录";
                    // 注册用户数 +1：计数存在 ServletContext 全局域，所有组件都能读
                    AtomicInteger count = (AtomicInteger) getServletContext().getAttribute("userCount");
                    if (count != null) {
                        count.incrementAndGet();
                    }
                } else {
                    message = "该用户名已被注册";
                }
            } else if ("login".equals(mode)) {
                // savedPassword 只在这个分支需要，放进来语义更清楚
                String savedPassword = users.get(username);
                if (savedPassword == null) {
                    message = "账号不存在，请先点「注册」";
                } else if (savedPassword.equals(password)) {
                    success = true;
                    message = "登录成功";
                    HttpSession session = request.getSession();
                    request.changeSessionId();      // 防会话固定，必须在 getSession 之后
                    session.setAttribute("name.html.user", username);
                    session.setMaxInactiveInterval(30 * 60);
                } else {
                    message = "密码不正确";
                }
            } else {
                message = "未知操作，请从登录页提交";
            }
        }

        // 4. 输出结果页（带上注册用户数）
        writeResult(response, success, message, username, columns, usersOf(request), countOf(request));

    }

    @Override
    public void destroy() {
        super.destroy();
        System.out.println("destroy");
    }

    @SuppressWarnings("unchecked")
    private Map<String, String> usersOf(HttpServletRequest request) {
        return (Map<String, String>) request.getServletContext().getAttribute("users");
    }

    // 读注册用户数；万一没有初始化，兜底返回 0，避免空指针
    private int countOf(HttpServletRequest request) {
        AtomicInteger count = (AtomicInteger) request.getServletContext().getAttribute("userCount");
        return count == null ? 0 : count.get();
    }

    private void writeResult(HttpServletResponse response, boolean success, String message,
                             String username, String[] columns, Map<String, String> users,
                             int userCount) throws IOException {
        String color = success ? "#236b58" : "#c0392b";
        String columnText = (columns == null || columns.length == 0) ? "未选择" : String.join("、", columns);

        PrintWriter out = response.getWriter();
        out.println("<!doctype html><html lang=\"zh-CN\"><head><meta charset=\"UTF-8\">");
        out.println("<title>处理结果</title>");
        out.println("<style>body{margin:0;background:#f5f3ef;color:#273534;font:16px/1.8 'Microsoft YaHei',sans-serif;}");
        out.println(".card{max-width:520px;margin:60px auto;padding:32px;background:#fff;border:1px solid #dfe5df;border-radius:10px;}");
        out.println("h1{margin:0 0 16px;color:" + color + ";}p{margin:6px 0;color:#63726b;}a{color:#236b58;}</style>");
        out.println("</head><body><div class=\"card\">");
        out.println("<h1>" + esc(message) + "</h1>");
        out.println("<p>用户名：" + esc(username) + "</p>");
        out.println("<p>关注栏目：" + esc(columnText) + "</p>");
        out.println("<p>注册用户数：" + userCount + "</p>");
        out.println("<p>已注册用户：" + esc(String.valueOf(users.keySet())) + "</p>");
        out.println("<p><a href=\"name.html\">返回登录页</a></p>");
        out.println("</div></body></html>");
    }

    // 简单转义，防止用户名里带 < > 破坏页面
    private String esc(String value) {
        if (value == null) {
            return "";
        }
        return value.replace("&", "&amp;").replace("<", "&lt;")
                .replace(">", "&gt;").replace("\"", "&quot;");
    }
}
