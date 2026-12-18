package com.jiehiong.blog.dao;

import com.jiehiong.blog.entity.User;

import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * User 行映射器：一行 user 记录 → 一个 User 对象。
 */
public class UserRowMapper implements RowMapper<User> {

    @Override
    public User map(ResultSet rs) throws SQLException {
        User user = new User();
        user.setId(rs.getInt("id"));
        user.setUsername(rs.getString("username"));
        user.setPassword(rs.getString("password"));
        return user;
    }
}
