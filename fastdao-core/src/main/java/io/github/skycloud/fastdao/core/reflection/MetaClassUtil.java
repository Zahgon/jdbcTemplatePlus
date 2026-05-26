/**
 * @(#)MetaClassUtil.java, 11月 06, 2019.
 * <p>
 */
package io.github.skycloud.fastdao.core.reflection;

import com.google.common.collect.Lists;
import io.github.skycloud.fastdao.core.models.Tuple;
import java.lang.annotation.Annotation;
import java.util.List;

/**
 * @author yuntian
 */
public class MetaClassUtil {

    public static <A extends Annotation> List<Tuple<MetaField, A>> getAnnotatedFields(MetaClass metaClass, Class<A> annotationClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
