package com.hypercell.orange.mff.intern.exception;

import lombok.Getter;

@Getter
public enum ErrorCode {
    USER_NOT_FOUND(4000, "User ID not found"),
    PRODUCT_NAME_INVALID(4001),
    QUANTITY_INVALID(4002),
    ;

    private final int code;
    private final String message;


    ErrorCode(int code) {
        this.code = code;
        this.message = name();
    }

    ErrorCode(int code, String message) {
        this.code = code;
        this.message = message;
    }
}
