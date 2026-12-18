package com.jiehiong.blog.dao;

import com.jiehiong.blog.util.DruidUtils;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * 通用数据访问层。
 *
 * 把重复的 JDBC 流程（取连接、建语句、填参数、执行、遍历、关闭）统一收口，
 * SQL、参数、行映射方式由调用方传入。所有查询都使用 PreparedStatement 防止 SQL 注入。
 */
public class BaseDao {

    /** 查询单条记录，查不到返回 null */
    public <T> T queryOne(String sql, RowMapper<T> rowMapper, Object... params) throws SQLException {
        try (Connection conn = DruidUtils.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            setParams(ps, params);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rowMapper.map(rs);
                }
            }
        } catch (Exception e) {
            throw new SQLException(e);
        }
        return null;
    }

    /** 查询多条记录，查不到返回空集合 */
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
        } catch (Exception e) {
            throw new SQLException(e);
        }
        return list;
    }

    /** 执行增删改，返回受影响行数 */
    public int update(String sql, Object... params) throws SQLException {
        try (Connection conn = DruidUtils.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            setParams(ps, params);
            return ps.executeUpdate();
        } catch (Exception e) {
            throw new SQLException(e);
        }
    }

    /** 按顺序填充占位符，下标从 1 开始 */
    private void setParams(PreparedStatement ps, Object... params) throws SQLException {
        if (params == null || params.length == 0) {
            return;
        }
        for (int i = 0; i < params.length; i++) {
            ps.setObject(i + 1, params[i]);
        }
    }
}
