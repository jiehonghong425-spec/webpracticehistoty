package com.jiehiong.blog.dao;

import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * 行映射器：把 ResultSet 当前行转换为一个实体对象。
 *
 * @param <T> 目标实体类型
 */
@FunctionalInterface
public interface RowMapper<T> {

    T map(ResultSet rs) throws SQLException;
}
