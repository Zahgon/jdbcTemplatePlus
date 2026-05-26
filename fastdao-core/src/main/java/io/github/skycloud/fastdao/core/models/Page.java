/**
 * @(#)Page.java, 10月 25, 2019.
 * <p>
 */
package io.github.skycloud.fastdao.core.models;

/**
 * @author yuntian
 */
public class Page {

    private int limit;

    private int offset;

    private int total;

    private boolean hasNext;

    public static Page byLimit(int offset, int limit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Page byPage(int pageNumber, int pageSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getPageNumber() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getPageSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getTotal() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getLimit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getOffset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasNext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTotal(int total) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
