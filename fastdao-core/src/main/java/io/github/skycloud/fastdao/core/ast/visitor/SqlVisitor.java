/**
 * @(#)SqlVisitor.java, 10月 12, 2019.
 * <p>
 */
package io.github.skycloud.fastdao.core.ast.visitor;

import io.github.skycloud.fastdao.core.ast.ValueParser;

/**
 * @author yuntian
 */
public abstract class SqlVisitor implements Visitor {

    protected StringBuilder sb;

    protected String tableName;

    protected ValueParser valueParser;

    protected boolean isLegal = true;

    public SqlVisitor(String tableName, ValueParser valueParser) {
        this.sb = new StringBuilder();
        this.tableName = tableName;
        this.valueParser = valueParser;
    }

    public String getTableName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SqlVisitor setTableName(String tableName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isLegal() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getSql() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
