package lab.loginvuemvc.dao;

import lab.loginvuemvc.util.DruidUtils;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * 通用数据库操作层。
 * <p>
 * 把各 DAO 中重复的 JDBC 流程（获取连接、创建语句、设置参数、执行、遍历、关闭资源）
 * 统一收口到这里；SQL 语句、参数、行映射方式由调用方通过参数传入。
 * <p>
 * 三个变化点对应三个参数：{@code sql}（查什么）、{@code params}（条件是什么）、
 * {@code rowMapper}（结果怎么封装）。
 */
public class BaseDao {

    /**
     * 查询一条记录，返回一个对象。查不到返回 null。
     *
     * @param sql       带 ? 占位符的查询语句
     * @param rowMapper 行映射器，决定一行记录如何封装成 T
     * @param params    按顺序对应 SQL 中 ? 的参数，可省略
     * @param <T>       实体类型
     * @return 实体对象；没有匹配记录时返回 null
     * @throws SQLException 数据库访问异常
     */
    public <T> T queryOne(String sql, RowMapper<T> rowMapper, Object... params) throws SQLException {
        try (Connection conn = DruidUtils.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            setParams(ps, params);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rowMapper.map(rs);
                }
            }
        }
        return null;
    }

    /**
     * 查询全部记录，返回对象集合。查不到返回空集合（不是 null）。
     *
     * @param sql       带 ? 占位符的查询语句
     * @param rowMapper 行映射器
     * @param params    按顺序对应 SQL 中 ? 的参数，可省略
     * @param <T>       实体类型
     * @return 实体对象集合，永不为 null
     * @throws SQLException 数据库访问异常
     */
    public <T> List<T> queryAll(String sql, RowMapper<T> rowMapper, Object... params) throws SQLException {
        List<T> list = new ArrayList<>();

        try (Connection conn = DruidUtils.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            setParams(ps, params);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(rowMapper.map(rs));
                }
            }
        }
        return list;
    }

    /**
     * 执行增删改，返回受影响的行数。
     *
     * @param sql    带 ? 占位符的 insert / update / delete 语句
     * @param params 按顺序对应 SQL 中 ? 的参数，可省略
     * @return 受影响的行数
     * @throws SQLException 数据库访问异常
     */
    public int update(String sql, Object... params) throws SQLException {
        try (Connection conn = DruidUtils.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            setParams(ps, params);
            return ps.executeUpdate();
        }
    }

    /**
     * 查询单个统计值，如 select count(*) from user。
     *
     * @param sql    返回单行单列数值的语句
     * @param params 按顺序对应 SQL 中 ? 的参数，可省略
     * @return 统计值；无结果时返回 0
     * @throws SQLException 数据库访问异常
     */
    public long queryCount(String sql, Object... params) throws SQLException {
        try (Connection conn = DruidUtils.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            setParams(ps, params);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getLong(1);
                }
            }
        }
        return 0L;
    }

    /**
     * 按顺序把参数填入 SQL 的 ? 占位符，下标从 1 开始。
     * 使用 setObject 统一处理，可适配字符串、数字、日期等常见类型。
     */
    private void setParams(PreparedStatement ps, Object... params) throws SQLException {
        if (params == null || params.length == 0) {
            return;
        }
        for (int i = 0; i < params.length; i++) {
            ps.setObject(i + 1, params[i]);
        }
    }
}
