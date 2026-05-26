/**
 * @(#)RangeConditionAst.java, 11月 01, 2019.
 * <p>
 */
package io.github.skycloud.fastdao.core.ast.conditions;

import io.github.skycloud.fastdao.core.ast.SqlAst;
import io.github.skycloud.fastdao.core.ast.visitor.Visitor;
import lombok.Getter;

/**
 * @author yuntian
 */
@Getter
public class RangeConditionAst implements RangeCondition, SqlAst {

    private String field;

    private Object gt;

    private Object lt;

    private boolean egt = false;

    private boolean elt = false;

    public RangeConditionAst(String field) {
        this.field = field;
    }

    @Override
    public io.github.skycloud.fastdao.core.ast.conditions.RangeConditionAst gt(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public io.github.skycloud.fastdao.core.ast.conditions.RangeConditionAst gte(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public io.github.skycloud.fastdao.core.ast.conditions.RangeConditionAst lt(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public io.github.skycloud.fastdao.core.ast.conditions.RangeConditionAst lte(Object value) {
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
