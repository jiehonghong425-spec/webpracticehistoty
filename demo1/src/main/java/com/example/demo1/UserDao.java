package com.example.demo1;

import com.example.demo1.util.DruidUtils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.ArrayList;
import java.util.List;

/**
 * 用户表的数据库访问类：一个文件里包含连接配置与增删改查。
 *
 * 对应的表结构（在 MySQL 里先执行）：
 * CREATE DATABASE demo1 DEFAULT CHARACTER SET utf8mb4;
 * USE demo1;
 * CREATE TABLE users (
 *     id         INT AUTO_INCREMENT PRIMARY KEY,
 *     username   VARCHAR(50)  NOT NULL UNIQUE,
 *     password   VARCHAR(100) NOT NULL,
 *     created_at DATETIME DEFAULT CURRENT_TIMESTAMP
 * ) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;
 *
 * 使用前只需要改下面三个常量。
 */
public class UserDao {

    /** 连接串：库名 demo1，四个参数分别解决 SSL、公钥、时区、中文编码 */
    private static final String URL =
            "jdbc:mysql://localhost:3306/demo1"
            + "?useSSL=false"
            + "&allowPublicKeyRetrieval=true"
            + "&serverTimezone=Asia/Shanghai"
            + "&characterEncoding=UTF-8";

    private static final String USER = "root";

    /** 改成你本机 MySQL 的密码 */
    private static final String PASSWORD = "hjh615122";

    static {
        try {
            // 驱动只注册一次，写在静态块里
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new ExceptionInInitializerError(
                    "找不到 MySQL 驱动，检查 pom.xml 里的 mysql-connector-j 是否写了 scope=provided");
        }
    }

    /** 每次调用取一条新连接，用完由 try-with-resources 自动关闭 */
    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    // ==================== 增 ====================

    /**
     * 新增一个用户。
     *
     * @return true 表示插入成功；false 表示用户名已存在（数据库唯一索引挡住了）
     */
    public boolean insert(String username, String password) {
        String sql = "INSERT INTO users(username, password) VALUES(?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, password);
            return ps.executeUpdate() == 1;

        } catch (SQLIntegrityConstraintViolationException dup) {
            // 唯一索引冲突：用户名重复
            return false;
        } catch (SQLException e) {
            throw new RuntimeException("新增用户失败：" + e.getMessage(), e);
        }
    }

    // ==================== 删 ====================

    /**
     * 按用户名删除。
     *
     * @return true 表示确实删掉了一行；false 表示这个用户名本来就不存在
     */
    public boolean deleteByUsername(String username) {
        String sql = "DELETE FROM users WHERE username = ?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, username);
            return ps.executeUpdate() == 1;

        } catch (SQLException e) {
            throw new RuntimeException("删除用户失败：" + e.getMessage(), e);
        }
    }

    // ==================== 改 ====================

    /**
     * 修改密码。
     *
     * @return true 表示改到了；false 表示用户不存在
     */
    public boolean updatePassword(String username, String newPassword) {
        String sql = "UPDATE users SET password = ? WHERE username = ?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, newPassword);
            ps.setString(2, username);
            return ps.executeUpdate() == 1;

        } catch (SQLException e) {
            throw new RuntimeException("修改密码失败：" + e.getMessage(), e);
        }
    }

    // ==================== 查 ====================

    /**
     * 按用户名查一条。
     *
     * @return 查到返回 User；查不到返回 null
     */
    public User findByUsername(String username) {
        String sql = "SELECT username, password FROM users WHERE username = ?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, username);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new User(rs.getString("username"), rs.getString("password"));
                }
                return null;
            }

        } catch (SQLException e) {
            throw new RuntimeException("查询用户失败：" + e.getMessage(), e);
        }
    }

    /** 查全部，按注册顺序返回 */
    public List<User> findAll() {
        String sql = "SELECT username, password FROM users ORDER BY id";
        List<User> list = new ArrayList<>();
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new User(rs.getString("username"), rs.getString("password")));
            }
            return list;

        } catch (SQLException e) {
            throw new RuntimeException("查询用户列表失败：" + e.getMessage(), e);
        }
    }

    /** 统计注册人数 */
    public int count() {
        String sql = "SELECT COUNT(*) FROM users";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            return rs.next() ? rs.getInt(1) : 0;

        } catch (SQLException e) {
            throw new RuntimeException("统计用户数失败：" + e.getMessage(), e);
        }
    }

    // ==================== 实验9：连接池 + 登录校验 ====================

    /**
     * 按用户名和密码在 user 表中查找用户（实验9 第4题）。
     *
     * 与上面几个方法有两点不同：
     *   1. 连接来自 DruidUtils 连接池，调用 close() 是归还连接而不是断开物理连接；
     *   2. 操作的是实验9 新建的 user 表（含 id、username、password 等字段）。
     *
     * @return 查到返回带 id 的 User；用户名或密码不匹配返回 null
     */
    public User findByNameAndPass(String username, String password) throws Exception {
        String sql = "SELECT id, username, password FROM `user` WHERE username = ? AND password = ?";

        try (Connection connection = DruidUtils.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            // 占位符下标从 1 开始，顺序与 SQL 中 ? 出现的顺序一致
            statement.setString(1, username);
            statement.setString(2, password);

            try (ResultSet rs = statement.executeQuery()) {
                if (rs.next()) {
                    User user = new User();
                    user.setId(rs.getInt("id"));
                    user.setUsername(rs.getString("username"));
                    user.setPassword(rs.getString("password"));
                    return user;
                }
            }
        }
        return null;
    }

    // ==================== 自测入口 ====================

    /**
     * 填好密码后，在 IDEA 里右键运行这个方法，就能把增删改查全部走一遍。
     * 控制台会打印每一步的结果，最后数据库里不会留下测试数据。
     */
    public static void main(String[] args) {
        UserDao dao = new UserDao();
        String name = "test_user";

        System.out.println("0. 清理上次残留：" + dao.deleteByUsername(name));

        System.out.println("1. 新增：" + dao.insert(name, "111111"));
        System.out.println("2. 重复新增（应为 false）：" + dao.insert(name, "222222"));

        User found = dao.findByUsername(name);
        System.out.println("3. 按名查询：" + (found == null ? "null" : found.getUsername() + " / " + found.getPassword()));

        System.out.println("4. 改密码：" + dao.updatePassword(name, "999999"));
        User updated = dao.findByUsername(name);
        System.out.println("5. 改后密码：" + (updated == null ? "null" : updated.getPassword()));

        System.out.println("6. 总数：" + dao.count());
        System.out.println("7. 全部用户：");
        for (User u : dao.findAll()) {
            System.out.println("     " + u.getUsername() + " / " + u.getPassword());
        }

        System.out.println("8. 删除：" + dao.deleteByUsername(name));
        System.out.println("9. 删除后再查（应为 null）：" + dao.findByUsername(name));
        System.out.println("10. 删除后总数：" + dao.count());
    }
}
