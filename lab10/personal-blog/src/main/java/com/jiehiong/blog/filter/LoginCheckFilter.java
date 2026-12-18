package com.jiehiong.blog.filter;

import com.jiehiong.blog.entity.User;
import com.jiehiong.blog.util.Constants;
import com.jiehiong.blog.util.JsonUtils;
import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

/**
 * 登录状态校验过滤器。
 *
 * 在请求到达受保护 Servlet 前，通过 getSession(false) 检查是否已登录：
 * 未登录返回 401 和 JSON 提示并拦截；已登录调用 chain.doFilter 放行。
 */
public class LoginCheckFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;

        resp.setContentType("application/json;charset=UTF-8");
        resp.setHeader("Cache-Control", "no-store");

        HttpSession session = req.getSession(false);
        Object loginUser = (session == null) ? null : session.getAttribute(Constants.SESSION_USER);

        if (!(loginUser instanceof User)) {
            resp.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            resp.getWriter().write(JsonUtils.message(false, "未登录或登录已过期"));
            return;
        }

        chain.doFilter(request, response);
    }
}
