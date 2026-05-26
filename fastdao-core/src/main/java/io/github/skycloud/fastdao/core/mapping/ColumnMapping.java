/**
 * @(#)FieldMapper.java, 9月 28, 2019.
 * <p>
 */
package io.github.skycloud.fastdao.core.mapping;

import io.github.skycloud.fastdao.core.plugins.Pluggable;
import java.sql.JDBCType;

/**
 * @author yuntian
 */
public class ColumnMapping implements Pluggable {

    private String fieldName;

    private String columnName;

    private Class javaType;

    private JdbcType jdbcType;

    private TypeHandler handler;

    private boolean primary;

    private RowMapping rowMapping;

    public String getFieldName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ColumnMapping setFieldName(String fieldName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getColumnName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ColumnMapping setColumnName(String columnName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Class getJavaType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ColumnMapping setJavaType(Class javaType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JdbcType getJdbcType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ColumnMapping setJdbcType(JdbcType jdbcType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TypeHandler getHandler() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ColumnMapping setHandler(TypeHandler handler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isPrimary() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ColumnMapping setPrimary(boolean primary) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public RowMapping getRowMapping() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ColumnMapping setRowMapping(RowMapping rowMapping) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
