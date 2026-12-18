package com.example.demo1.database;

import java.sql.Connection;
import java.sql.DriverManager;

/**
 * 实验9 第1题：独立连接数据库测试。
 *
 * 只做两件事：加载驱动、获取连接。控制台能打印出 Connection 对象，
 * 说明驱动、URL、账号、密码、库名五项配置全部正确。
 */
public class TestConnection {

    public static void main(String[] args) throws Exception {

        // 1. 加载并注册驱动程序（JDBC 4.0 之后可省略，这里显式写出来便于观察流程）
        Class.forName("com.mysql.cj.jdbc.Driver");

        // 2. 通过 DriverManager 获取连接
        //    四个附加参数依次解决：不校验 SSL、允许取公钥、指定时区、指定中文编码
        String url = "jdbc:mysql://localhost:3306/demo1"
                + "?useSSL=false"
                + "&allowPublicKeyRetrieval=true"
                + "&serverTimezone=Asia/Shanghai"
                + "&characterEncoding=UTF-8";
        String username = "root";
        String password = "hjh615122";

        // try-with-resources：离开代码块自动关闭连接
        try (Connection conn = DriverManager.getConnection(url, username, password)) {
            System.out.println("连接成功！" + conn);
        }
    }
}
