package com.hypercell.orange.mff.intern.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class ExceptionHandlerAdvice {
    @ExceptionHandler(ValidationException.class)
    public ResponseEntity<ExceptionData> handleValidationException(ValidationException e) {
        return new ResponseEntity<>(e.getExceptionData(), HttpStatus.BAD_REQUEST);
    }
}
