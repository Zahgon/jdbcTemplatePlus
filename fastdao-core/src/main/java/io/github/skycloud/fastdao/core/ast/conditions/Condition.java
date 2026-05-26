/**
 * @(#)Condition.java, 9月 10, 2019.
 * <p>
 */
package io.github.skycloud.fastdao.core.ast.conditions;

import java.util.Collection;

/**
 * @author yuntian
 * all Condition can be get from this class, but only or/and method is recommaned
 * other condition is recommend to create by define a static {@link io.github.skycloud.fastdao.core.models.Column}
 * <p>
 * all Condition class is provided to user by an interface, this is just to hide some unsafe method
 */
public interface Condition {

    boolean isLegal();

    boolean isEmpty();

    static AndCondition and() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static AndCondition and(Condition condition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static OrCondition or() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static OrCondition or(Condition condition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static EqualCondition equal(String column, Object... value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static EqualCondition equal(String column, Collection value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static RangeCondition range(String column) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static LikeCondition like(String column, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static IsNullCondition isNull(String column) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
