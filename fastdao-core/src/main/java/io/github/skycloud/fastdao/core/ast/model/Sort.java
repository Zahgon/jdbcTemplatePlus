/**
 * @(#)Order.java, 10月 01, 2019.
 * <p>
 */
package io.github.skycloud.fastdao.core.ast.model;

import io.github.skycloud.fastdao.core.ast.enums.OrderEnum;

/**
 * @author yuntian
 */
public class Sort {

    private String field;

    private OrderEnum order;

    public Sort(String field, OrderEnum order) {
        this.field = field;
        this.order = order;
    }

    public String getField() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public OrderEnum getOrder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
