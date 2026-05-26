/**
 * @(#)InsertRequestAst.java, 11月 01, 2019.
 * <p>
 */
package io.github.skycloud.fastdao.core.ast.request;

import com.google.common.collect.Maps;
import io.github.skycloud.fastdao.core.ast.SqlAst;
import io.github.skycloud.fastdao.core.ast.visitor.Visitor;
import io.github.skycloud.fastdao.core.exceptions.IllegalConditionException;
import io.github.skycloud.fastdao.core.exceptions.IllegalRequestException;
import io.github.skycloud.fastdao.core.models.Column;
import java.util.Collection;
import java.util.Map;
import java.util.function.Function;

/**
 * @author yuntian
 */
public class InsertRequestAst implements InsertRequest, SqlAst {

    private Map<String, Object> updateFields = Maps.newLinkedHashMap();

    private Function<IllegalConditionException, ?> onSyntaxError;

    private Map<String, Object> onDuplicateKeyUpdateFields = Maps.newLinkedHashMap();

    private boolean reuse = true;

    @Override
    public InsertRequest addUpdateField(Column field, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public InsertRequest addUpdateField(String field, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public InsertRequest addOnDuplicateUpdateField(Column... fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public InsertRequest addOnDuplicateUpdateField(String... fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public InsertRequest addOnDuplicateUpdateField(Column field, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public InsertRequest addOnDuplicateUpdateField(String field, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public InsertRequest addOnDuplicateUpdateField(Collection fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Map<String, Object> getUpdateFields() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, Object> getOnDuplicateKeyUpdateFields() {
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
    public void accept(Visitor visitor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SqlAst copy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
