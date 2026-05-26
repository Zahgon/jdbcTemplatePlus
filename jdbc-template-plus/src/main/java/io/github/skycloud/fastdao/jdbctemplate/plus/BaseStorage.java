/**
 * @(#)AbstractStorage.java, 9月 26, 2019.
 * <p>
 */
package io.github.skycloud.fastdao.jdbctemplate.plus;

import com.google.common.collect.Lists;
import com.google.common.reflect.TypeToken;
import io.github.skycloud.fastdao.core.Storage;
import io.github.skycloud.fastdao.core.ast.SqlAst;
import io.github.skycloud.fastdao.core.ast.request.FieldUpdateRequest;
import io.github.skycloud.fastdao.core.ast.conditions.EqualConditionAst;
import io.github.skycloud.fastdao.core.ast.request.CountRequest;
import io.github.skycloud.fastdao.core.ast.request.CountRequestAst;
import io.github.skycloud.fastdao.core.ast.request.DeleteRequest;
import io.github.skycloud.fastdao.core.ast.request.DeleteRequestAst;
import io.github.skycloud.fastdao.core.ast.request.InsertRequest;
import io.github.skycloud.fastdao.core.ast.request.InsertRequestAst;
import io.github.skycloud.fastdao.core.ast.request.QueryRequest;
import io.github.skycloud.fastdao.core.ast.request.QueryRequestAst;
import io.github.skycloud.fastdao.core.ast.request.UpdateRequest;
import io.github.skycloud.fastdao.core.ast.request.UpdateRequestAst;
import io.github.skycloud.fastdao.core.exceptions.IllegalRequestException;
import io.github.skycloud.fastdao.core.mapping.ColumnMapping;
import io.github.skycloud.fastdao.core.mapping.RowMapping;
import io.github.skycloud.fastdao.core.reflection.MetaClass;
import io.github.skycloud.fastdao.core.reflection.MetaField;
import io.github.skycloud.fastdao.core.models.Page;
import io.github.skycloud.fastdao.core.models.QueryResult;
import io.github.skycloud.fastdao.core.models.Tuple;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcOperations;
import java.util.Collection;
import java.util.List;
import java.util.function.Consumer;

/**
 * @author yuntian
 */
public abstract class BaseStorage<DATA, PRIM_KEY> implements Storage<DATA, PRIM_KEY>, InitializingBean {

    private Class<DATA> dataClass;

    private MetaClass metaClass;

    private RowMapping rowMapping;

    @Override
    public void afterPropertiesSet() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DATA selectByPrimaryKey(PRIM_KEY primaryKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<DATA> selectByPrimaryKeys(Collection<PRIM_KEY> primaryKeys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SafeVarargs
    @Override
    public final List<DATA> selectByPrimaryKeys(PRIM_KEY... primaryKeys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<DATA> selectPage(QueryRequest request, Page page) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DATA selectOne(QueryRequest queryRequest) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> List<T> selectSingleField(QueryRequest queryRequest, Class<T> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<QueryResult<DATA>> selectAdvance(QueryRequest queryRequest) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int insert(DATA model) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int insertSelective(DATA model) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int insert(InsertRequest insertRequest, Consumer<Number> doWithGeneratedKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int updateByPrimaryKey(DATA model) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int updateByPrimaryKeySelective(DATA model) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int deleteByPrimaryKey(PRIM_KEY primaryKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<DATA> select(QueryRequest queryRequest) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int count(CountRequest countRequest) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int update(UpdateRequest updateRequest) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int delete(DeleteRequest deleteRequest) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected abstract NamedParameterJdbcOperations getJdbcTemplate();

    private int insert(DATA t, boolean selective) {
        InsertRequestAst request = new InsertRequestAst().notReuse();
        fillFieldUpdateRequest(t, request, true, selective);
        return insert(request, (key) -> {
            metaClass.getMetaField(rowMapping.getPrimaryKeyColumn().getFieldName()).invokeSetter(t, key);
        });
    }

    private int updateByPrimaryKey(DATA data, boolean selective) {
        UpdateRequestAst request = new UpdateRequestAst().notReuse();
        ColumnMapping primaryColumn = rowMapping.getPrimaryKeyColumn();
        fillFieldUpdateRequest(data, request, false, selective);
        Object primaryKeyValue = metaClass.getMetaField(primaryColumn.getFieldName()).invokeGetter(data);
        request.setCondition(new EqualConditionAst(primaryColumn.getColumnName(), primaryKeyValue));
        return JdbcTemplateSqlHelper.update(getJdbcTemplate(), request, dataClass);
    }

    private void fillFieldUpdateRequest(DATA source, FieldUpdateRequest request, boolean fillPrimary, boolean selective) {
        for (ColumnMapping columnMapping : rowMapping.getColumnMapping()) {
            if (columnMapping.isPrimary() && !fillPrimary) {
                continue;
            }
            MetaField metaField = metaClass.getMetaField(columnMapping.getFieldName());
            Object value = metaField.invokeGetter(source);
            if (selective && value == null) {
                continue;
            }
            request.addUpdateField(columnMapping.getColumnName(), value);
        }
    }
}
