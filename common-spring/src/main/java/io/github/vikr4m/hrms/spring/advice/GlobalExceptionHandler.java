package io.github.vikr4m.hrms.spring.advice;

import io.github.vikr4m.hrms.common.exception.ErrorCode;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.bind.MethodArgumentNotValidException;

import io.github.vikr4m.hrms.common.exception.BusinessException;
import io.github.vikr4m.hrms.common.response.ErrorResponse;

import java.util.HashMap;
import java.util.Map;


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


//    handleResourceNotFoundException(){}
//    handleUnauthorizedException(){}
//    handleConstraintViolationException(){}
//    handleException(){}

}
