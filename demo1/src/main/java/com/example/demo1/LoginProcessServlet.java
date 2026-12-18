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

        // 实验9：改为查询数据库验证用户，不再与固定账号密码比较
        UserDao userDao = new UserDao();
        User found;
        try {
            found = userDao.findByNameAndPass(user.getUsername(), user.getPassword());
        } catch (Exception e) {
            throw new ServletException("查询数据库失败", e);
        }

        boolean valid = found != null;
        if (valid) {
            // 补上数据库中的主键，便于会话中标识当前用户
            user.setId(found.getId());
        }
        // 验证结束后抹掉密码，会话中不保留明文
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
