package com.example.demo1.database;

import com.alibaba.druid.pool.DruidDataSource;
import com.example.demo1.util.DruidUtils;

import java.sql.Connection;

/**
 * 实验9 第3题：Druid 连接池测试。
 *
 * 连接不再由 DriverManager 直接创建，而是由 DruidUtils 从池中借出。
 * 打印连接对象和池的统计信息，即可判断连接池是否初始化成功。
 */
public class TestDruid {

    public static void main(String[] args) throws Exception {

        // 从连接池借一条连接（源码内部就是 dataSource.getConnection()）
        try (Connection conn = DruidUtils.getConnection()) {
            System.out.println("连接成功！" + conn);
        }

        // 连接归还后查看池状态：初始连接数、空闲数、活跃数
        DruidDataSource ds = (DruidDataSource) DruidUtils.getDataSource();
        System.out.println("初始连接数：" + ds.getInitialSize());
        System.out.println("当前空闲连接数：" + ds.getPoolingCount());
        System.out.println("当前活跃连接数：" + ds.getActiveCount());
        System.out.println("最大连接数：" + ds.getMaxActive());
    }
}
