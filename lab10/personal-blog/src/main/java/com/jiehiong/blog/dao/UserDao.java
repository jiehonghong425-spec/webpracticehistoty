package com.jiehiong.blog.dao;

import com.jiehiong.blog.entity.User;

import java.sql.SQLException;

/**
 * 用户表数据访问类，封装用户相关 SQL。
 */
public class UserDao {

    private final BaseDao baseDao = new BaseDao();
    private final UserRowMapper userRowMapper = new UserRowMapper();

    /**
     * 按用户名和密码查询用户，用于登录验证。
     *
     * @return 匹配返回 User；用户名或密码错误返回 null
     */
    public User findByLogin(String username, String password) throws SQLException {
        String sql = "SELECT id, username, password FROM user WHERE username = ? AND password = ?";
        return baseDao.queryOne(sql, userRowMapper, username, password);
    }
}
