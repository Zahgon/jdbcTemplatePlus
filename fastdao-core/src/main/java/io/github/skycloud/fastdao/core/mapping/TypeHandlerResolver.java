/**
 * @(#)HandlerResolver.java, 10月 03, 2019.
 * <p>
 */
package io.github.skycloud.fastdao.core.mapping;

import com.alibaba.fastjson.JSONObject;
import com.google.common.collect.Maps;
import io.github.skycloud.fastdao.core.exceptions.FastDAOException;
import io.github.skycloud.fastdao.core.mapping.handlers.*;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * @author yuntian
 */
public class TypeHandlerResolver {

    private static final Map<Class, TypeHandler> defaultHandlerMap = Maps.newConcurrentMap();

    private static final Map<Class, Map<JdbcType, TypeHandler>> typeHanlderMap = Maps.newConcurrentMap();

    static {
        register(String.class, new StringTypeHandler());
        register(Integer.class, new IntegerTypeHandler());
        register(int.class, new IntegerTypeHandler());
        register(Long.class, new LongTypeHandler());
        register(long.class, new LongTypeHandler());
        register(Date.class, new DateTypeHandler());
        register(Boolean.class, new BooleanTypeHandler());
        register(boolean.class, new BooleanTypeHandler());
        register(Double.class, new DoubleTypeHandler());
        register(double.class, new DoubleTypeHandler());
        register(JSONObject.class, new FastJsonTypeHandler());
        register(Long.class, JdbcType.TIMESTAMP, new Timestamp2LongTypeHandler());
        register(Long.class, JdbcType.TIME, new Timestamp2LongTypeHandler());
        register(Long.class, JdbcType.DATE, new Timestamp2LongTypeHandler());
        register(Date.class, JdbcType.BIGINT, new Bigint2DateTypeHandler());
    }

    public synchronized static void register(Class clazz, TypeHandler handler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public synchronized static void register(Class clazz, JdbcType jdbcType, TypeHandler handler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static TypeHandler getTypeHandler(Class clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static TypeHandler getTypeHandler(Class clazz, JdbcType jdbcType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
