package io.github.vikr4m.hrms.common.exception;

public class UnauthorizedException extends BusinessException {

    public UnauthorizedException() {
        super(ErrorCode.AUTH_ACCESS_DENIED);
    }

    // additional constructors...
}
