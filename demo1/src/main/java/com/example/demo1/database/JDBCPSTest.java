package com.example.demo1.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

/**
 * 实验9 第2题（2）：PreparedStatement 对象练习。
 *
 * 依次完成插入、修改、删除三条记录，控制台打印受影响的行数。
 * 与 Statement 的区别有三点：SQL 用 ? 占位、执行前 setXxx 赋值、可预编译防注入。
 */
public class JDBCPSTest {

    private static final String URL = "jdbc:mysql://localhost:3306/demo1"
            + "?useSSL=false"
            + "&allowPublicKeyRetrieval=true"
            + "&serverTimezone=Asia/Shanghai"
            + "&characterEncoding=UTF-8";

    public static void main(String[] args) throws Exception {

        Class.forName("com.mysql.cj.jdbc.Driver");

        // 三个操作共用一条连接，用 try-with-resources 保证最后自动关闭
        try (Connection conn = DriverManager.getConnection(URL, "root", "hjh615122")) {

            // ========== 1. 插入 ==========
            String insertSql = "INSERT INTO `user`(username, city, sex, password) VALUES(?,?,?,?)";
            try (PreparedStatement preStmt = conn.prepareStatement(insertSql)) {
                preStmt.setString(1, "tommy");
                preStmt.setString(2, "BeiJing");
                preStmt.setString(3, "女");
                preStmt.setString(4, "123");

                // executeUpdate 用于增删改，返回受影响的行数
                int i = preStmt.executeUpdate();
                System.out.println("插入" + i + "条数据成功！");
            }

            // ========== 2. 修改 ==========
            String updateSql = "UPDATE `user` SET city = ? WHERE username = ?";
            try (PreparedStatement preStmt = conn.prepareStatement(updateSql)) {
                preStmt.setString(1, "ShangHai");
                preStmt.setString(2, "tommy");

                int i = preStmt.executeUpdate();
                System.out.println("修改" + i + "条数据成功！");
            }

            // ========== 3. 删除 ==========
            String deleteSql = "DELETE FROM `user` WHERE username = ?";
            try (PreparedStatement preStmt = conn.prepareStatement(deleteSql)) {
                preStmt.setString(1, "tommy");

                int i = preStmt.executeUpdate();
                System.out.println("删除" + i + "条数据成功！");
            }
        }
    }
}
