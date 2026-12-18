package com.jiehiong.blog.service;

import com.jiehiong.blog.dao.UserDao;
import com.jiehiong.blog.entity.User;

import java.sql.SQLException;

/**
 * 登录业务层，负责登录参数处理与用户验证。
 */
public class LoginService {

    private final UserDao userDao = new UserDao();

    /**
     * 验证用户名和密码。
     *
     * @return 验证成功返回 User；参数为空或验证失败返回 null
     */
    public User login(String username, String password) {
        if (username == null || username.isBlank() || password == null || password.isEmpty()) {
            return null;
        }
        try {
            return userDao.findByLogin(username.trim(), password);
        } catch (SQLException e) {
            throw new RuntimeException("登录验证失败：" + e.getMessage(), e);
        }
    }
}
