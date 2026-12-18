package com.jiehiong.blog.dao;

import com.jiehiong.blog.entity.Article;

import java.sql.SQLException;
import java.util.List;

/**
 * 文章表数据访问类，封装文章列表查询与新增。
 */
public class ArticleDao {

    private final BaseDao baseDao = new BaseDao();
    private final ArticleRowMapper articleRowMapper = new ArticleRowMapper();

    /** 查询全部文章，按发布时间倒序，同时 JOIN 出作者名 */
    public List<Article> findAll() throws SQLException {
        String sql = "SELECT a.id, a.user_id, a.title, a.content, a.create_time, u.username AS author "
                + "FROM article a LEFT JOIN user u ON a.user_id = u.id "
                + "ORDER BY a.create_time DESC";
        return baseDao.queryAll(sql, articleRowMapper);
    }

    /** 新增一篇文章，返回受影响行数 */
    public int insert(Article article) throws SQLException {
        String sql = "INSERT INTO article (user_id, title, content, create_time) VALUES (?, ?, ?, ?)";
        return baseDao.update(sql,
                article.getUserId(),
                article.getTitle(),
                article.getContent(),
                article.getCreateTime());
    }
}
