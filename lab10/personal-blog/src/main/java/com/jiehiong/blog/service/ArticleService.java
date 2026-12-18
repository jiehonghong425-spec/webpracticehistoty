package com.jiehiong.blog.service;

import com.jiehiong.blog.dao.ArticleDao;
import com.jiehiong.blog.entity.Article;

import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.List;

/**
 * 文章业务层，负责文章列表查询与发布逻辑。
 */
public class ArticleService {

    private final ArticleDao articleDao = new ArticleDao();

    /** 查询全部文章 */
    public List<Article> listArticles() {
        try {
            return articleDao.findAll();
        } catch (SQLException e) {
            throw new RuntimeException("查询文章列表失败：" + e.getMessage(), e);
        }
    }

    /**
     * 发布文章。系统自动补全发布时间，作者来自登录用户。
     *
     * @return 发布成功返回 true；参数不完整返回 false
     */
    public boolean publishArticle(Integer userId, String title, String content) {
        if (userId == null || title == null || title.isBlank()
                || content == null || content.isBlank()) {
            return false;
        }

        Article article = new Article();
        article.setUserId(userId);
        article.setTitle(title.trim());
        article.setContent(content);
        article.setCreateTime(new Timestamp(System.currentTimeMillis()));

        try {
            return articleDao.insert(article) == 1;
        } catch (SQLException e) {
            throw new RuntimeException("发布文章失败：" + e.getMessage(), e);
        }
    }
}
