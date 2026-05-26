/**
 * @(#)LikeConditionAst.java, 11月 01, 2019.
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
public class LikeConditionAst implements LikeCondition, SqlAst {

    private String field;

    private Object value;

    private boolean matchLeft = false;

    private boolean matchRight = false;

    public LikeConditionAst(String field, Object value) {
        this.field = field;
        this.value = value;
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
    public LikeConditionAst matchLeft() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LikeConditionAst matchRight() {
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
