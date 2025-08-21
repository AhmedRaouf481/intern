package com.hypercell.orange.mff.intern.exception;

import lombok.Getter;

@Getter
public class ValidationException extends Exception {
    private final ExceptionData exceptionData;

    public ValidationException(ErrorCode errorCode) {
        super(errorCode.getMessage());
        this.exceptionData = new ExceptionData(errorCode.getCode(), errorCode.getMessage());
    }

    public ValidationException(ErrorCode errorCode, String message) {
        super(message);
        this.exceptionData = new ExceptionData(errorCode.getCode(), message);
    }
}
