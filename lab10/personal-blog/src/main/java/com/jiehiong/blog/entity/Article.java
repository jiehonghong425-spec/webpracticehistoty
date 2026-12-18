package com.jiehiong.blog.entity;

import java.sql.Timestamp;

/**
 * 文章实体，对应数据库 article 表。
 * author 不是表中字段，由查询时 JOIN user 表得到，用于列表展示作者名。
 */
public class Article {

    private Integer id;
    private Integer userId;
    private String title;
    private String content;
    private Timestamp createTime;

    /** 作者用户名，来自关联查询 user.username */
    private String author;

    public Article() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public Timestamp getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Timestamp createTime) {
        this.createTime = createTime;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }
}
