package lab.loginvuemvc.dao;

import lab.loginvuemvc.entity.Article;

import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Article 实体行映射器：一行 article 记录 → 一个 Article 对象。
 */
public class ArticleRowMapper implements RowMapper<Article> {

    @Override
    public Article map(ResultSet rs) throws SQLException {
        Article article = new Article();
        article.setId(rs.getInt("id"));
        article.setTitle(rs.getString("title"));
        article.setSummary(rs.getString("summary"));
        article.setContent(rs.getString("content"));
        article.setCategory(rs.getString("category"));
        article.setCreateTime(rs.getTimestamp("create_time"));
        article.setViewCount(rs.getInt("view_count"));
        return article;
    }
}
