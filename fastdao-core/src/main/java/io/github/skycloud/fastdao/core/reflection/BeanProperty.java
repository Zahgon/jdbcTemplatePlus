/**
 * @(#)BeanProperty.java, 10月 11, 2019.
 * <p>
 */
package io.github.skycloud.fastdao.core.reflection;

import java.lang.annotation.Annotation;
import java.util.List;

/**
 * @author yuntian
 */
class BeanProperty {

    private String name;

    private Class type;

    private String getterName;

    private String setterName;

    private List<Annotation> annotations;

    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BeanProperty setName(String propName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Class getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BeanProperty setType(Class type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    String getGetterName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    BeanProperty setGetterName(String getterName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    String getSetterName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    BeanProperty setSetterName(String setterName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    List<Annotation> getAnnotations() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    BeanProperty setAnnotations(List<Annotation> annotations) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
