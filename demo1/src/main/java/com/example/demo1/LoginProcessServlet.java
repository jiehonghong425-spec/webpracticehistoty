package com.example.demo1;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import jakarta.servlet.ServletException;
import java.io.IOException;

@WebServlet("/loginform/todo/process-login")
public class LoginProcessServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException, ServletException {
        User user = (User) req.getAttribute("submittedUser");

        if (user == null) {
            resp.sendError(400);
            return;
        }

        boolean valid = "admin".equals(user.getUsername()) && "123456".equals(user.getPassword());
        user.setPassword(null);

        if (!valid) {
            // 失败重定向回登录页并带错误标记，避免表单重复提交
            resp.sendRedirect(req.getContextPath() + "/login.html?error=1");
            return;
        }

        // 登录状态只由 Session 保存
        HttpSession session = req.getSession();
        req.changeSessionId(); // 更换 Session id，防御会话固定攻击
        session.setAttribute("loginform.todo.user", user);
        session.setMaxInactiveInterval(30 * 60); // 30 分钟无操作失效

        // 登录成功后，让记住用户名 Servlet 处理 Cookie 和最终响应
        req.getRequestDispatcher("/loginform/todo/remember-username").forward(req, resp);
    }
}
