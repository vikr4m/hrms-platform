package io.github.vikr4m.hrms.spring.advice;

import io.github.vikr4m.hrms.common.exception.BusinessException;
import io.github.vikr4m.hrms.common.exception.ErrorCode;
import io.github.vikr4m.hrms.common.response.ErrorResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;


@RestControllerAdvice
public final class GlobalExceptionHandler {

    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<ErrorResponse> handleBusinessException(BusinessException exception, HttpServletRequest request) {
        return ResponseEntity
                .status(exception.getErrorCode().getHttpStatus())
                .body(ErrorResponse.of(
                                exception.getErrorCode(),
                                exception.getMessage(),
                                request.getRequestURI()
                        )
                );
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleMethodArgumentNotValidException(
            MethodArgumentNotValidException exception,
            HttpServletRequest request
    ) {

        BindingResult bindingResult = exception.getBindingResult();
        Map<String, String> fieldErrors = new HashMap<>();
        ErrorCode errorCode = ErrorCode.VALIDATION_FAILED;

        for (FieldError fieldError : bindingResult.getFieldErrors()) {
            fieldErrors.put(fieldError.getField(), fieldError.getDefaultMessage());
        }

        return ResponseEntity
                .status(errorCode.getHttpStatus())
                .body(ErrorResponse.validation(
                                errorCode,
                                errorCode.getMessage(),
                                request.getRequestURI(),
                                fieldErrors
                        )
                );
    }

    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<ErrorResponse> handleConstraintViolationException(
            ConstraintViolationException exception,
            HttpServletRequest request) {
        Set<ConstraintViolation<?>> constraintViolations = exception.getConstraintViolations();
        Map<String, String> fieldErrors = new HashMap<>();
        ErrorCode errorCode = ErrorCode.VALIDATION_FAILED;

        for (ConstraintViolation<?> violation : constraintViolations) {
            fieldErrors.put(violation.getPropertyPath().toString(), violation.getMessage());
        }

        return ResponseEntity
                .status(errorCode.getHttpStatus())
                .body(
                        ErrorResponse.validation(
                                errorCode,
                                errorCode.getMessage(),
                                request.getRequestURI(),
                                fieldErrors
                        )
                );
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleException(
            Exception exception,
            HttpServletRequest request
    ) {
            ErrorCode errorCode = ErrorCode.INTERNAL_SERVER_ERROR;

            return ResponseEntity
                    .status(errorCode.getHttpStatus())
                    .body(
                            ErrorResponse.of(
                                    errorCode,
                                    errorCode.getMessage(),
                                    request.getRequestURI()
                            )
                    );
    }


}
