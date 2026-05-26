package io.github.skycloud.fastdao.core.mapping.handlers;

import io.github.skycloud.fastdao.core.exceptions.ResultSetHandleException;
import io.github.skycloud.fastdao.core.mapping.TypeHandler;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * @author yuntian
 */
public abstract class BaseTypeHandler<T> implements TypeHandler<T> {

    @Override
    public Object parseParam(T param) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T getResult(ResultSet rs, String columnName) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public abstract T getNullableValue(ResultSet rs, String columnName) throws SQLException;
}
