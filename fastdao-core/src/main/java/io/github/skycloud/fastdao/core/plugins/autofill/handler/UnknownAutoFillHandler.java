package io.github.skycloud.fastdao.core.plugins.autofill.handler;

import io.github.skycloud.fastdao.core.ast.request.Request;
import io.github.skycloud.fastdao.core.plugins.autofill.AutoFillHandler;

/**
 * @author yuntian
 */
public class UnknownAutoFillHandler implements AutoFillHandler {

    @Override
    public Object handle(Request request) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
