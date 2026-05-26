/**
 * @(#)EqualConditionAst.java, 11月 01, 2019.
 * <p>
 */
package io.github.skycloud.fastdao.core.ast.conditions;

import com.google.common.collect.Lists;
import io.github.skycloud.fastdao.core.ast.SqlAst;
import io.github.skycloud.fastdao.core.ast.visitor.Visitor;
import lombok.Getter;
import org.apache.commons.collections4.CollectionUtils;
import java.util.Collection;

/**
 * @author yuntian
 */
@Getter
public class EqualConditionAst implements EqualCondition, SqlAst {

    private String field;

    private Object value;

    public EqualConditionAst(String field, Object... value) {
        this.field = field;
        if (value.length == 1) {
            this.value = value[0];
        } else {
            this.value = Lists.newArrayList(value);
        }
    }

    public EqualConditionAst(String field, Collection value) {
        this.field = field;
        if (value == null || value.isEmpty()) {
            return;
        }
        if (value.size() == 1) {
            this.value = value.iterator().next();
        } else {
            this.value = value;
        }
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
