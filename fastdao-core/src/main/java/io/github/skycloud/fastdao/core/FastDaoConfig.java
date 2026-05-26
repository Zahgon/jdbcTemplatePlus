/**
 * @(#)FastDaoConfig.java, 10月 13, 2019.
 * <p>
 */
package io.github.skycloud.fastdao.core;

/**
 * @author yuntian
 * configuration class, currently is very simple and only support for jdbcTemplate and Mysql
 */
public class FastDaoConfig {

    private static FastDaoConfig config = new FastDaoConfig();

    public static FastDaoConfig getConfig() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean mapUnderscoreToCamelCase = false;

    public boolean isMapUnderscoreToCamelCase() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMapUnderscoreToCamelCase(boolean mapUnderscoreToCamelCase) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
