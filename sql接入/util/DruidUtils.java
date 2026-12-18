package com.example.demo1.util;

import com.alibaba.druid.pool.DruidDataSourceFactory;

import javax.sql.DataSource;
import java.io.InputStream;
import java.sql.Connection;
import java.util.Properties;

/**
 * Druid 连接池工具类。
 *
 * 类加载时读取 resources 下的 druid.properties，创建唯一的数据源对象；
 * 之后所有 DAO 都通过 getConnection() 从池中借连接，而不是重新建立物理连接。
 */
public class DruidUtils {

    /** 整个应用共享一个数据源，DruidDataSource 内部自带连接池 */
    private static final DataSource DATA_SOURCE;

    static {
        // 这个工程是扁平目录 + packagePrefix，配置文件会被 IDEA 拷到 com/example/demo1/ 下，
        // 而打包成 war 后在 WEB-INF/classes/ 根目录，所以两处都找一次
        InputStream resource = DruidUtils.class.getClassLoader()
                .getResourceAsStream("druid.properties");
        if (resource == null) {
            resource = DruidUtils.class.getClassLoader()
                    .getResourceAsStream("com/example/demo1/druid.properties");
        }

        try (InputStream in = resource) {

            if (in == null) {
                throw new IllegalStateException("未找到 druid.properties，应放在工程根目录或 WEB-INF/classes 下");
            }

            Properties pro = new Properties();
            pro.load(in);

            // 工厂根据配置创建数据源，内部会完成驱动的注册与连接池初始化
            DATA_SOURCE = DruidDataSourceFactory.createDataSource(pro);

        } catch (Exception e) {
            // 静态初始化失败时抛出错误，避免后续拿到 null 数据源
            throw new ExceptionInInitializerError(e);
        }
    }

    /** 获取数据源，需要统计连接池状态时使用 */
    public static DataSource getDataSource() {
        return DATA_SOURCE;
    }

    /** 从连接池借一条连接；close() 时归还到池中，而不是断开物理连接 */
    public static Connection getConnection() throws Exception {
        return DATA_SOURCE.getConnection();
    }

    /** 手动归还连接，等价于 conn.close()；保留该方法便于教学对照 */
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
