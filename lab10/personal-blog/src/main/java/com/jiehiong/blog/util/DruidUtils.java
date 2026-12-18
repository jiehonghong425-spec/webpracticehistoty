package com.jiehiong.blog.util;

import com.alibaba.druid.pool.DruidDataSourceFactory;

import javax.sql.DataSource;
import java.io.InputStream;
import java.sql.Connection;
import java.util.Properties;

/**
 * Druid 连接池工具类。
 *
 * 类加载时读取 classpath 下的 druid.properties，创建全局唯一数据源；
 * 所有 DAO 通过 getConnection() 从池中借连接，连接 close() 时自动归还池中。
 */
public class DruidUtils {

    private static final DataSource DATA_SOURCE;

    static {
        try (InputStream in = DruidUtils.class.getClassLoader()
                .getResourceAsStream("druid.properties")) {

            if (in == null) {
                throw new IllegalStateException("未找到 druid.properties，应放在 resources 下");
            }

            Properties pro = new Properties();
            pro.load(in);
            DATA_SOURCE = DruidDataSourceFactory.createDataSource(pro);

        } catch (Exception e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    /** 获取全局数据源 */
    public static DataSource getDataSource() {
        return DATA_SOURCE;
    }

    /** 从连接池借一条连接 */
    public static Connection getConnection() throws Exception {
        return DATA_SOURCE.getConnection();
    }

    /** 归还连接，等价于 conn.close() */
    public static void close(Connection conn) {
        if (conn != null) {
            try {
                conn.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
