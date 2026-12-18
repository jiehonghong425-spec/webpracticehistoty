package com.jiehiong.blog.dao;

import com.jiehiong.blog.entity.Article;

import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Article 行映射器：一行 article 记录 → 一个 Article 对象。
 * 查询语句必须 JOIN user 表并选出 username AS author。
 */
public class ArticleRowMapper implements RowMapper<Article> {

    @Override
    public Article map(ResultSet rs) throws SQLException {
        Article article = new Article();
        article.setId(rs.getInt("id"));
        article.setUserId(rs.getInt("user_id"));
        article.setTitle(rs.getString("title"));
        article.setContent(rs.getString("content"));
        article.setCreateTime(rs.getTimestamp("create_time"));
        article.setAuthor(rs.getString("author"));
        return article;
    }
}
