package com.example.demo1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;

/**
 * 教材示例的仿写版本：最原始的 JDBC 五步走，用来验证数据库连接是否正常。
 *
 * 和教材的区别只有三处：
 *   1. 库从 jdbc_demo 换成 demo1
 *   2. 表从 t_space 换成 users
 *   3. 字段从 id/name/type/launchTime 换成 id/username/password/created_at
 *
 * 运行这个类，只要控制台能把表里的行打出来，就说明驱动、URL、账号、密码、库、表六项全部正确。
 */
public class SqlConnect {

    public static void main(String[] args) throws SQLException {

        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;

        try {
            // 1. 加载并注册驱动程序
            Class.forName("com.mysql.cj.jdbc.Driver");

            // 2. 通过 DriverManager 类获取数据库连接
            String url = "jdbc:mysql://localhost:3306/demo1";
            String username = "root";
            String password = "hjh615122";
            conn = DriverManager.getConnection(url, username, password);

            // 3. 通过 Connection 对象获取 Statement 对象
            stmt = conn.createStatement();

            // 4. 执行 SQL 语句
            String sql = "SELECT * FROM users";
            rs = stmt.executeQuery(sql);

            // 5. 操作 ResultSet 结果集，通过列名获取指定字段的值
            System.out.println("id\tusername\tpassword\tcreated_at");
            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("username");
                String pwd = rs.getString("password");
                Timestamp created = rs.getTimestamp("created_at");
                System.out.println(id + "\t" + name + "\t" + pwd + "\t" + created);
            }

        } catch (Exception e) {
            // 出异常时把完整堆栈打出来，方便对着错误信息定位问题
            e.printStackTrace();
        } finally {
            // 6. 关闭连接，释放资源，顺序与打开顺序相反
            if (rs != null) {
                rs.close();
            }
            if (stmt != null) {
                stmt.close();
            }
            if (conn != null) {
                conn.close();
            }
        }
    }
}
