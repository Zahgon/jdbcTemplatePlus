/**
 * @(#)ShardUtil.java, 10月 07, 2019.
 * <p>
 */
package io.github.skycloud.fastdao.core.plugins.shard;

/**
 * @author yuntian
 */
public class ShardUtil {

    private static ThreadLocal<String> threadLocalSuffix = new ThreadLocal<>();

    private static ThreadLocal<Boolean> autoClear = new ThreadLocal<>();

    public static void setShardSuffixOnce(String suffix) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void setShardSuffixTillClear(String suffix) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void clearShardSuffix() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String getCurrentSuffix() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean needAutoClear() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
