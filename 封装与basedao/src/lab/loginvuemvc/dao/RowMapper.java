package lab.loginvuemvc.dao;

import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * 行映射器：把 ResultSet 当前游标指向的一行记录，转换为一个 Java 实体对象。
 * <p>
 * 它是 BaseDao 与各实体之间的“转换契约”：BaseDao 负责连接、执行、遍历，
 * 具体“这一行怎么变成一个对象”交给实现类完成。
 *
 * @param <T> 目标实体类型
 */
@FunctionalInterface
public interface RowMapper<T> {

    /**
     * 把结果集当前行转换为实体对象。
     * 调用前 BaseDao 已保证 rs.next() 返回 true，游标停在一条有效记录上。
     *
     * @param rs 结果集，游标指向当前行
     * @return 封装好的实体对象
     * @throws SQLException 读取列值失败时抛出
     */
    T map(ResultSet rs) throws SQLException;
}
