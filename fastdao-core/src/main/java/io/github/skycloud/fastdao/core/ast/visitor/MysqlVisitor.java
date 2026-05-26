/**
 * @(#)SqlVisitor.java, 10月 01, 2019.
 * <p>
 */
package io.github.skycloud.fastdao.core.ast.visitor;

import io.github.skycloud.fastdao.core.ast.SqlAst;
import io.github.skycloud.fastdao.core.ast.ValueParser;
import io.github.skycloud.fastdao.core.ast.conditions.AndConditionAst;
import io.github.skycloud.fastdao.core.ast.conditions.Condition;
import io.github.skycloud.fastdao.core.ast.conditions.EqualConditionAst;
import io.github.skycloud.fastdao.core.ast.conditions.IsNullConditionAst;
import io.github.skycloud.fastdao.core.ast.conditions.LikeConditionAst;
import io.github.skycloud.fastdao.core.ast.conditions.OrConditionAst;
import io.github.skycloud.fastdao.core.ast.conditions.RangeConditionAst;
import io.github.skycloud.fastdao.core.ast.constants.SQLConstant;
import io.github.skycloud.fastdao.core.ast.model.Sort;
import io.github.skycloud.fastdao.core.ast.model.SortLimitClause;
import io.github.skycloud.fastdao.core.ast.model.SqlFunction;
import io.github.skycloud.fastdao.core.ast.request.DeleteRequestAst;
import io.github.skycloud.fastdao.core.ast.request.InsertRequestAst;
import io.github.skycloud.fastdao.core.ast.request.QueryRequestAst;
import io.github.skycloud.fastdao.core.ast.request.UpdateRequestAst;
import io.github.skycloud.fastdao.core.exceptions.IllegalConditionException;
import io.github.skycloud.fastdao.core.exceptions.IllegalRequestException;
import io.github.skycloud.fastdao.core.models.Column;
import org.apache.commons.collections4.CollectionUtils;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.function.Consumer;
import static io.github.skycloud.fastdao.core.ast.constants.SQLConstant.SPACE;
import static io.github.skycloud.fastdao.core.ast.constants.SQLConstant.UNQUOTE;

/**
 * @author yuntian
 */
public class MysqlVisitor extends SqlVisitor {

    public MysqlVisitor(String tableName, ValueParser valueParser) {
        super(tableName, valueParser);
    }

    @Override
    public void visit(QueryRequestAst request) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void visitHaving(Condition condition) {
        // if no condition exist then return all data
        if (condition == null) {
            return;
        }
        if (!condition.isLegal()) {
            throw new IllegalConditionException("condition has null value or is empty");
        }
        if (condition.isEmpty()) {
            return;
        }
        sb.append(SQLConstant.HAVING);
        ((SqlAst) condition).accept(this);
    }

    private void visitGroupBy(List<Object> groupByField) {
        if (CollectionUtils.isEmpty(groupByField)) {
            return;
        }
        sb.append(SQLConstant.GROUP_BY);
        visitCollection(groupByField, field -> {
            if (field instanceof String) {
                visitField((String) field);
            } else if (field instanceof SqlFunction) {
                visitFunction((SqlFunction) field, true);
            }
        }, SQLConstant.COMMA);
    }

    private void visitWhereClause(Condition condition) {
        // if no condition exist then return all data
        if (condition == null) {
            return;
        }
        if (!condition.isLegal()) {
            throw new IllegalConditionException("condition has null value or is empty");
        }
        if (condition.isEmpty()) {
            return;
        }
        sb.append(SQLConstant.WHERE);
        ((SqlAst) condition).accept(this);
    }

    @Override
    public void visit(SortLimitClause sortLimitClause) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void visitFieldSetClause(Map<String, Object> setFields) {
        visitCollection(setFields.entrySet(), (entry) -> {
            visitField(entry.getKey());
            sb.append(SQLConstant.EQUAL);
            visitValue(entry.getKey(), entry.getValue());
        }, SQLConstant.COMMA);
    }

    private void visitValueInsertClause(Map<String, Object> setFields) {
        sb.append(SQLConstant.LB);
        visitCollection(setFields.entrySet(), entry -> visitField(entry.getKey()), SQLConstant.COMMA);
        sb.append(SQLConstant.RB);
        sb.append(SQLConstant.VALUES);
        sb.append(SQLConstant.LB);
        visitCollection(setFields.entrySet(), entry -> visitValue(entry.getKey(), entry.getValue()), SQLConstant.COMMA);
        sb.append(SQLConstant.RB);
    }

    @Override
    public void visit(UpdateRequestAst request) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(DeleteRequestAst request) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(InsertRequestAst request) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(AndConditionAst condition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(OrConditionAst condition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(EqualConditionAst condition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(RangeConditionAst condition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(LikeConditionAst condition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(IsNullConditionAst condition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void visit(Sort sort) {
        visitField(sort.getField());
        sb.append(sort.getOrder().name());
        sb.append(SQLConstant.SPACE);
    }

    protected void visitValue(String field, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void visitFunction(SqlFunction function, boolean isValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void visitField(String field) {
        sb.append(UNQUOTE);
        sb.append(field);
        sb.append(UNQUOTE);
        sb.append(SPACE);
    }

    private <T> void visitCollection(Collection<T> collection, Consumer<T> action, String separator) {
        boolean first = true;
        for (T t : collection) {
            if (first) {
                first = false;
            } else {
                sb.append(separator);
            }
            action.accept(t);
        }
    }

    private <T extends Condition> void visitConditions(Collection<T> collection, Consumer<T> action, String separator) {
        boolean first = true;
        for (T t : collection) {
            if (t.isEmpty()) {
                continue;
            }
            if (first) {
                first = false;
            } else {
                sb.append(separator);
            }
            action.accept(t);
        }
    }
}
