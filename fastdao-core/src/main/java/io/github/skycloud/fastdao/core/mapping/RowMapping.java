/**
 * @(#)ClassMapper.java, 9月 28, 2019.
 * <p>
 */
package io.github.skycloud.fastdao.core.mapping;

import io.github.skycloud.fastdao.core.FastDaoConfig;
import io.github.skycloud.fastdao.core.annotation.PrimaryKey;
import io.github.skycloud.fastdao.core.annotation.Table;
import io.github.skycloud.fastdao.core.exceptions.FastDAOException;
import io.github.skycloud.fastdao.core.exceptions.MetaDataException;
import io.github.skycloud.fastdao.core.plugins.Pluggable;
import io.github.skycloud.fastdao.core.reflection.MetaClass;
import io.github.skycloud.fastdao.core.reflection.MetaField;
import io.github.skycloud.fastdao.core.util.NameUtil;
import io.github.skycloud.fastdao.core.util.SingletonCache;
import java.lang.annotation.Annotation;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * @author yuntian
 */
public class RowMapping implements Pluggable {

    private final static Map<Class, RowMapping> rowMappings = new SingletonCache<>(new ConcurrentHashMap<>(16), RowMapping::newInstance);

    private Class javaClass;

    private Map<String, ColumnMapping> fieldNameMap = new HashMap<>(16);

    private Map<String, ColumnMapping> columnNameMap = new HashMap<>(16);

    private ColumnMapping primaryKey;

    private String tableName;

    public static RowMapping of(Class clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static RowMapping newInstance(Class clazz) {
        RowMapping rowMapping = new RowMapping(clazz);
        rowMapping.invokePlugin(clazz);
        return rowMapping;
    }

    protected RowMapping(Class clazz) {
        MetaClass metaClass = MetaClass.of(clazz);
        this.javaClass = clazz;
        this.tableName = getTableName(metaClass);
        for (MetaField metaField : metaClass.metaFields()) {
            String columnName = FastDaoConfig.getConfig().isMapUnderscoreToCamelCase() ? NameUtil.mapUnderscoreToCamelCase(metaField.getFieldName()) : metaField.getFieldName();
            ColumnMapping columnMapping = new ColumnMapping().setColumnName(columnName).setJavaType(metaField.getFieldType()).setFieldName(metaField.getFieldName()).setHandler(TypeHandlerResolver.getTypeHandler(metaField.getFieldType())).setPrimary(false).setRowMapping(this).invokePlugin(clazz);
            if (columnMapping == null) {
                continue;
            }
            this.fieldNameMap.put(columnMapping.getFieldName(), columnMapping);
            this.columnNameMap.put(columnMapping.getColumnName(), columnMapping);
            if (isPrimaryField(metaField)) {
                columnMapping.setPrimary(true);
                setPrimaryKey(columnMapping);
            }
        }
    }

    public Class getJavaClass() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ColumnMapping getPrimaryKeyColumn() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setJavaClass(Class javaClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ColumnMapping getColumnMappingByFieldName(String propName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ColumnMapping getColumnMappingByColumnName(String columnName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String columnName2FieldName(String columnName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String fieldName2ColumnName(String fieldName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean isPrimaryField(MetaField metaField) {
        Annotation annotation = metaField.getAnnotation(PrimaryKey.class);
        return annotation != null;
    }

    private void setPrimaryKey(ColumnMapping columnMapping) {
        if (primaryKey != null) {
            throw new RuntimeException("has multiple @PrimaryKey annotation");
        }
        primaryKey = columnMapping;
    }

    private String getTableName(MetaClass metaClass) {
        Table table = metaClass.getAnnotation(Table.class);
        if (table == null) {
            throw new MetaDataException("class {} doesn't have @Table annotation", metaClass.getJavaClass());
        }
        return table.tableName();
    }

    public String getTableName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Collection<ColumnMapping> getColumnMapping() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, ColumnMapping> getFieldNameMap() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
