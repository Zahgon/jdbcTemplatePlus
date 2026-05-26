/**
 * @(#)CountRequestAst.java, 11月 01, 2019.
 * <p>
 */
package io.github.skycloud.fastdao.core.ast.request;

import io.github.skycloud.fastdao.core.ast.SqlAst;
import io.github.skycloud.fastdao.core.ast.conditions.Condition;
import io.github.skycloud.fastdao.core.ast.enums.SqlFunEnum;
import io.github.skycloud.fastdao.core.ast.model.SqlFunction;
import io.github.skycloud.fastdao.core.ast.visitor.Visitor;
import io.github.skycloud.fastdao.core.exceptions.IllegalConditionException;
import io.github.skycloud.fastdao.core.models.Column;
import lombok.Getter;
import java.util.function.Function;

/**
 * @author yuntian
 */
@Getter
public class CountRequestAst implements CountRequest, SqlAst {

    private boolean distinct;

    private String countField;

    private Condition condition;

    private Function<IllegalConditionException, ?> onSyntaxError;

    @Override
    public CountRequest setCountField(String field) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CountRequest setCountField(Column field) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CountRequest distinct() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CountRequest setCondition(Condition condition) {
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
     * count request is kind of QueryRequest and no longer need visitor method due to SQL function support
     */
    @Override
    public void accept(Visitor visitor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * count request is translate to QueryRequest by copy
     */
    @Override
    public SqlAst copy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
