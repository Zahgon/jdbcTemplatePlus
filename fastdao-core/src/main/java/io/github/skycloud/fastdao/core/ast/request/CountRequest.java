/**
 * @(#)ICountRequest.java, 10月 20, 2019.
 * <p>
 */
package io.github.skycloud.fastdao.core.ast.request;

import io.github.skycloud.fastdao.core.models.Column;

/**
 * @author yuntian
 */
public interface CountRequest extends ConditionalRequest<CountRequest> {

    static CountRequest newInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * SELECT DISTINCT COUNT(*) ...
     */
    CountRequest distinct();

    /**
     * SELECT COUNT(field)
     */
    CountRequest setCountField(String field);

    /**
     * SELECT COUNT(field)
     */
    CountRequest setCountField(Column field);
}
