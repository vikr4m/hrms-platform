package io.github.vikr4m.hrms.auth.exception;

import io.github.vikr4m.hrms.common.exception.BusinessException;
import io.github.vikr4m.hrms.common.exception.ErrorCode;

public class AuthenticationException extends BusinessException {

    public AuthenticationException(ErrorCode errorCode) {
        super(errorCode);
    }

    public AuthenticationException(ErrorCode errorCode, String message){
        super(errorCode,message);
    }
}
