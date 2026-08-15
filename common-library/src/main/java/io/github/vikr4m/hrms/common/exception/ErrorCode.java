package io.github.vikr4m.hrms.common.exception;

import lombok.Getter;

@Getter
public enum ErrorCode {
    //common
    INTERNAL_SERVER_ERROR("COMMON_001",
            "An unexpected error occurred.",
            500),

    RESOURCE_NOT_FOUND("COMMON_002",
            "The requested resource was not found.",
            404),

    RESOURCE_ALREADY_EXISTS("COMMON_003",
            "The requested resource already exists.",
            409),

    //validation
    VALIDATION_FAILED("VALIDATION_001",
            "Request validation failed.",
            400),

    //Authentication
    AUTH_INVALID_CREDENTIALS("AUTH_001",
            "Invalid username or password.",
            401),

    AUTH_ACCESS_DENIED("AUTH_002",
            "Access Denied.",
            403),

    AUTH_TOKEN_EXPIRED("AUTH_003",
            "Authentication token has expired.",
            401),

    //Database
    DATABASE_ERROR("DATABASE_001",
            "A database error occurred.",
            500);

    private final String code;
    private final String message;
    private final int httpStatus;

    ErrorCode(String code, String message, int httpStatus) {
        this.code = code;
        this.message = message;
        this.httpStatus = httpStatus;
    }
}
