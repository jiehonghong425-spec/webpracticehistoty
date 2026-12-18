package com.example.demo1.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * 实验9 第2题（1）：通过常规 JDBC 访问数据库，查询表中全部记录。
 *
 * 完整走一遍 JDBC 六步：加载驱动 → 获取连接 → 创建 Statement →
 * 执行查询 → 遍历结果集 → 逆序关闭资源。
 * 这里刻意使用传统的 try-catch-finally，用来和后面 try-with-resources 的写法对照。
 */
public class TestJDBC {

    public static void main(String[] args) {

        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;

        try {
            // 1. 加载并注册驱动程序
            Class.forName("com.mysql.cj.jdbc.Driver");

            // 2. 获取连接
            String url = "jdbc:mysql://localhost:3306/demo1"
                    + "?useSSL=false"
                    + "&allowPublicKeyRetrieval=true"
                    + "&serverTimezone=Asia/Shanghai"
                    + "&characterEncoding=UTF-8";
            conn = DriverManager.getConnection(url, "root", "hjh615122");

            // 3. 通过 Connection 创建 Statement 对象
            stmt = conn.createStatement();

            // 4. 执行 SQL，拿到结果集
            String sql = "SELECT id, username, password, city, sex FROM `user`";
            rs = stmt.executeQuery(sql);

            // 5. 遍历结果集：next() 把游标下移一行，有数据返回 true
            System.out.println("id\tusername\tpassword\tcity\t\tsex");
            while (rs.next()) {
                int id = rs.getInt("id");
                String username = rs.getString("username");
                String password = rs.getString("password");
                String city = rs.getString("city");
                String sex = rs.getString("sex");
                System.out.println(id + "\t" + username + "\t\t" + password
                        + "\t\t" + city + "\t" + sex);
            }

        } catch (ClassNotFoundException e) {
            System.out.println("找不到驱动类，检查 mysql-connector-j 依赖");
            e.printStackTrace();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            // 6. 逆序关闭：ResultSet → Statement → Connection，每个都先判空
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
            if (stmt != null) {
                try {
                    stmt.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
            if (conn != null) {
                try {
                    conn.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}
