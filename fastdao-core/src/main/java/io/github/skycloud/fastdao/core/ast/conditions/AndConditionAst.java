/**
 * @(#)AndConditionAst.java, 11月 01, 2019.
 * <p>
 */
package io.github.skycloud.fastdao.core.ast.conditions;

import com.google.common.collect.Lists;
import io.github.skycloud.fastdao.core.ast.SqlAst;
import io.github.skycloud.fastdao.core.ast.visitor.Visitor;
import lombok.Getter;
import java.util.ArrayList;
import java.util.List;

/**
 * @author yuntian
 */
@Getter
public class AndConditionAst<T extends AndCondition> implements AndCondition<T>, SqlAst {

    private List<Condition> subConditions = Lists.newArrayList();

    private boolean allowEmpty = false;

    @Override
    public T and(Condition condition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T andOptional(Condition condition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T andIf(Condition condition, boolean preCondition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T allowEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isLegal() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isEmpty() {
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
