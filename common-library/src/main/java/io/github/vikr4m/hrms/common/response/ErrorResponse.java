package io.github.vikr4m.hrms.common.response;

import io.github.vikr4m.hrms.common.exception.ErrorCode;

import java.time.Instant;
import java.util.Map;

public record ErrorResponse(
        String errorCode,
        String message,
        String path,
        Instant timestamp,
        Map<String, String> fieldErrors
) {
    public static ErrorResponse of(ErrorCode code,
                                   String message,
                                   String path){
        return new ErrorResponse(
                code.getCode(),
                message,
                path,
                Instant.now(),
                null);
    }

    public static ErrorResponse validation(ErrorCode code,
                                           String message,
                                           String path, Map<String, String> errors){
        return new ErrorResponse(
                code.getCode(),
                message,
                path,
                Instant.now(),
                errors);
    }
}
