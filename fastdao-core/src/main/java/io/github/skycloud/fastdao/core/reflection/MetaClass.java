/**
 * @(#)MetaClass.java, 9月 27, 2019.
 * <p>
 */
package io.github.skycloud.fastdao.core.reflection;

import com.esotericsoftware.reflectasm.MethodAccess;
import com.google.common.collect.Maps;
import io.github.skycloud.fastdao.core.util.SingletonCache;
import org.apache.commons.collections4.CollectionUtils;
import java.lang.annotation.Annotation;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

/**
 * @author yuntian
 */
public class MetaClass {

    private final static Map<Class, MetaClass> metaClassMap = new SingletonCache<>(new ConcurrentHashMap<>(), MetaClass::newInstance);

    private Class clazz;

    private Map<String, MetaField> map;

    private List<Annotation> annotations;

    private MethodAccess methodAccess;

    public static MetaClass of(Class clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static MetaClass newInstance(Class clazz) {
        return new MetaClass(clazz);
    }

    private MetaClass(Class clazz) {
        this.methodAccess = MethodAccess.get(clazz);
        this.clazz = clazz;
        map = Maps.newHashMap();
        List<BeanProperty> properties = BeanPropertiesResolver.findBeanProperties(clazz);
        this.annotations = Arrays.stream(clazz.getAnnotations()).collect(Collectors.toList());
        for (BeanProperty property : properties) {
            MetaField metaField = new MetaField(this, property);
            map.put(property.getName(), metaField);
        }
    }

    MethodAccess getMethodAccess() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Iterable<MetaField> metaFields() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T extends Annotation> T getAnnotation(Class<T> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Class getJavaClass() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public MetaField getMetaField(String fieldName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
