/**
 * @(#)IUpdateRequest.java, 10月 20, 2019.
 * <p>
 */
package io.github.skycloud.fastdao.core.ast.request;

import io.github.skycloud.fastdao.core.ast.enums.OrderEnum;
import io.github.skycloud.fastdao.core.models.Column;

/**
 * @author yuntian
 */
public interface UpdateRequest extends Sortable<UpdateRequest>, ConditionalRequest<UpdateRequest>, FieldUpdateRequest<UpdateRequest> {

    static UpdateRequest newInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * override from {@link FieldUpdateRequest}
     */
    @Override
    UpdateRequest addUpdateField(String field, Object value);

    /**
     * override from {@link FieldUpdateRequest}
     */
    @Override
    UpdateRequest addUpdateField(Column field, Object value);

    /**
     * override from {@link Sortable}
     */
    @Override
    UpdateRequest limit(int limit);

    /**
     * override from {@link Sortable}
     */
    @Override
    UpdateRequest offset(int offset);

    /**
     * override from {@link Sortable}
     */
    @Override
    UpdateRequest addSort(Column column, OrderEnum order);

    /**
     * override from {@link Sortable}
     */
    @Override
    UpdateRequest addSort(String field, OrderEnum order);
}
