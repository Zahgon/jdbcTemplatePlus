/**
 * @(#)SortLimitClause.java, 10月 07, 2019.
 * <p>
 */
package io.github.skycloud.fastdao.core.ast.model;

import com.google.common.collect.Lists;
import io.github.skycloud.fastdao.core.ast.SqlAst;
import io.github.skycloud.fastdao.core.ast.enums.OrderEnum;
import io.github.skycloud.fastdao.core.ast.visitor.Visitor;
import java.util.List;

/**
 * @author yuntian
 */
public class SortLimitClause implements SqlAst {

    private List<Sort> sorts = Lists.newArrayList();

    private Integer limit;

    private Integer offset;

    public List<Sort> getSorts() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSorts(List<Sort> sorts) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getLimit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setLimit(Integer limit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getOffset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setOffset(Integer offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addSort(String field, OrderEnum order) {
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
