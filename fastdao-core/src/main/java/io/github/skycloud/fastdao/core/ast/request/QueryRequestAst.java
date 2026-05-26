/**
 * @(#)QueryRequestAst.java, 11月 01, 2019.
 * <p>
 */
package io.github.skycloud.fastdao.core.ast.request;

import com.google.common.collect.Lists;
import io.github.skycloud.fastdao.core.ast.SqlAst;
import io.github.skycloud.fastdao.core.ast.conditions.Condition;
import io.github.skycloud.fastdao.core.ast.enums.OrderEnum;
import io.github.skycloud.fastdao.core.ast.model.SortLimitClause;
import io.github.skycloud.fastdao.core.ast.model.SqlFunction;
import io.github.skycloud.fastdao.core.ast.visitor.Visitor;
import io.github.skycloud.fastdao.core.exceptions.IllegalConditionException;
import io.github.skycloud.fastdao.core.exceptions.IllegalRequestException;
import io.github.skycloud.fastdao.core.models.Column;
import lombok.Getter;
import java.util.Collection;
import java.util.List;
import java.util.function.Function;

/**
 * @author yuntian
 */
@Getter
public class QueryRequestAst implements QueryRequest, SqlAst, Sortable<QueryRequest> {

    private Condition condition;

    private boolean distinct;

    // this field is String or SqlFun.class
    private List<Object> selectFields = Lists.newArrayList();

    private List<Object> groupByFields = Lists.newArrayList();

    private Condition havingCondition;

    private SortLimitClause sortLimitClause = new SortLimitClause();

    private Function<IllegalConditionException, ?> onSyntaxError;

    private boolean reuse = true;

    @Override
    public QueryRequest addSelectFields(Column... fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public QueryRequest addSelectFields(SqlFunction... functions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public QueryRequest addSelectFields(String... fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public QueryRequest addSelectFields(Collection fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void addSelectField(Object field) {
        selectFields.add(field);
    }

    @Override
    public QueryRequest setCondition(Condition condition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public io.github.skycloud.fastdao.core.ast.request.QueryRequestAst distinct() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public QueryRequest groupBy(Column... columns) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public QueryRequest having(Condition condition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public QueryRequest limit(int limit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public QueryRequest offset(int offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public QueryRequest addSort(Column column, OrderEnum order) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public QueryRequest addSort(String field, OrderEnum order) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Condition getCondition() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T extends Request> T onSyntaxError(Function<IllegalConditionException, ?> action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Function<IllegalConditionException, ?> getOnSyntaxError() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T extends Request> T notReuse() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isReuse() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * override from {@link SqlAst}
     */
    @Override
    public SqlAst copy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * override from {@link SqlAst}
     */
    @Override
    public void accept(Visitor visitor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
