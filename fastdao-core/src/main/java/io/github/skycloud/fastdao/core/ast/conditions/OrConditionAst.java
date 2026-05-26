/**
 * @(#)OrConditionAst.java, 11月 01, 2019.
 * <p>
 */
package io.github.skycloud.fastdao.core.ast.conditions;

import com.google.common.collect.Lists;
import io.github.skycloud.fastdao.core.ast.SqlAst;
import io.github.skycloud.fastdao.core.ast.visitor.Visitor;
import java.util.ArrayList;
import java.util.List;

/**
 * @author yuntian
 */
public class OrConditionAst<T extends OrCondition> implements OrCondition<T>, SqlAst {

    private List<Condition> subConditions = Lists.newArrayList();

    private boolean allowEmpty = false;

    @Override
    public T or(Condition condition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T orOptional(Condition condition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T orIf(Condition condition, boolean preCondition) {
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

    public List<Condition> getSubConditions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
