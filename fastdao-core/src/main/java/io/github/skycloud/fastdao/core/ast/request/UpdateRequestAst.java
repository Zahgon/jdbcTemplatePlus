/**
 * @(#)UpdateRequestAst.java, 11月 01, 2019.
 * <p>
 */
package io.github.skycloud.fastdao.core.ast.request;

import com.google.common.collect.Maps;
import io.github.skycloud.fastdao.core.ast.SqlAst;
import io.github.skycloud.fastdao.core.ast.conditions.Condition;
import io.github.skycloud.fastdao.core.ast.enums.OrderEnum;
import io.github.skycloud.fastdao.core.ast.model.SortLimitClause;
import io.github.skycloud.fastdao.core.ast.visitor.Visitor;
import io.github.skycloud.fastdao.core.exceptions.IllegalConditionException;
import io.github.skycloud.fastdao.core.models.Column;
import lombok.Getter;
import java.util.Map;
import java.util.function.Function;

/**
 * @author yuntian
 */
@Getter
public class UpdateRequestAst implements UpdateRequest, SqlAst {

    private Map<String, Object> updateFields = Maps.newLinkedHashMap();

    private Condition condition;

    private SortLimitClause sortLimitClause = new SortLimitClause();

    private Function<IllegalConditionException, ?> onSyntaxError;

    private boolean reuse = true;

    @Override
    public UpdateRequest addUpdateField(String field, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UpdateRequest addUpdateField(Column field, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UpdateRequest setCondition(Condition condition) {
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

    @Override
    public UpdateRequest limit(int limit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UpdateRequest offset(int offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UpdateRequest addSort(Column column, OrderEnum order) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UpdateRequest addSort(String field, OrderEnum order) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void accept(Visitor visitor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SqlAst copy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
