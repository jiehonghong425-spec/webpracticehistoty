package com.jiehiong.blog.servlet;

import com.jiehiong.blog.entity.User;
import com.jiehiong.blog.service.ArticleService;
import com.jiehiong.blog.util.Constants;
import com.jiehiong.blog.util.JsonUtils;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

/**
 * 文章接口：
 * GET  /api/articles   查询文章列表
 * POST /api/newarticle 发布文章
 * 两个路径都由 LoginCheckFilter 保护，未登录会被拦截。
 */
@WebServlet({"/api/articles", "/api/newarticle"})
public class ArticleServlet extends HttpServlet {

    private final ArticleService articleService = new ArticleService();

    /** 查询文章列表 */
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("application/json;charset=UTF-8");
        resp.setHeader("Cache-Control", "no-store");

        try {
            resp.getWriter().write(JsonUtils.toJsonArray(articleService.listArticles()));
        } catch (Exception e) {
            e.printStackTrace();
            resp.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            resp.getWriter().write(JsonUtils.message(false, "查询文章失败，请稍后再试"));
        }
    }

    /** 发布文章 */
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setContentType("application/json;charset=UTF-8");
        resp.setHeader("Cache-Control", "no-store");

        String title = req.getParameter("title");
        String content = req.getParameter("content");

        if (title == null || title.isBlank() || content == null || content.isBlank()) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            resp.getWriter().write(JsonUtils.message(false, "标题和内容不能为空"));
            return;
        }

        User loginUser = (User) req.getSession().getAttribute(Constants.SESSION_USER);

        try {
            boolean ok = articleService.publishArticle(loginUser.getId(), title, content);
            if (ok) {
                resp.getWriter().write(JsonUtils.message(true, "发布成功"));
            } else {
                resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                resp.getWriter().write(JsonUtils.message(false, "发布失败，请检查输入"));
            }
        } catch (Exception e) {
            e.printStackTrace();
            resp.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            resp.getWriter().write(JsonUtils.message(false, "发布失败，请稍后再试"));
        }
    }
}
