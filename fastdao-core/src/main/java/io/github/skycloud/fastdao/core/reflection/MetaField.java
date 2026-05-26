/**
 * @(#)MetaField.java, 9月 27, 2019.
 * <p>
 */
package io.github.skycloud.fastdao.core.reflection;

import com.esotericsoftware.reflectasm.MethodAccess;
import org.apache.commons.collections4.CollectionUtils;
import java.lang.annotation.Annotation;
import java.util.List;

/**
 * @author yuntian
 */
public class MetaField {

    private String fieldName;

    private int getterIndex;

    private int setterIndex;

    private Class<?> fieldType;

    private MethodAccess methodAccess;

    private List<Annotation> annotations;

    MetaField(MetaClass metaClass, BeanProperty beanProperty) {
        this.methodAccess = metaClass.getMethodAccess();
        this.fieldType = beanProperty.getType();
        this.fieldName = beanProperty.getName();
        this.annotations = beanProperty.getAnnotations();
        this.getterIndex = methodAccess.getIndex(beanProperty.getGetterName());
        this.setterIndex = methodAccess.getIndex(beanProperty.getSetterName());
    }

    public <T extends Annotation> T getAnnotation(Class<T> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object invokeGetter(Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void invokeSetter(Object obj, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getFieldName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Class<?> getFieldType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
