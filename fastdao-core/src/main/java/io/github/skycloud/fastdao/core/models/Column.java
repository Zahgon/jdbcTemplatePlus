/**
 * @(#)Column.java, 9月 30, 2019.
 * <p>
 */
package io.github.skycloud.fastdao.core.models;

import io.github.skycloud.fastdao.core.ast.conditions.EqualCondition;
import io.github.skycloud.fastdao.core.ast.conditions.EqualConditionAst;
import io.github.skycloud.fastdao.core.ast.conditions.IsNullCondition;
import io.github.skycloud.fastdao.core.ast.conditions.IsNullConditionAst;
import io.github.skycloud.fastdao.core.ast.conditions.LikeCondition;
import io.github.skycloud.fastdao.core.ast.conditions.LikeConditionAst;
import io.github.skycloud.fastdao.core.ast.conditions.RangeCondition;
import io.github.skycloud.fastdao.core.ast.conditions.RangeConditionAst;
import java.util.Collection;

/**
 * @author yuntian
 */
public class Column {

    public Column(String name) {
        this.name = name;
        this.sqlFunctions = new SqlFunctions(this);
    }

    private final String name;

    private SqlFunctions sqlFunctions;

    public EqualCondition eq(Object... value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public EqualCondition eq(Collection value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public RangeCondition gt(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public RangeCondition lt(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public RangeCondition gte(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public RangeCondition lte(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public LikeCondition like(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public IsNullCondition isNull() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SqlFunctions fun() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
