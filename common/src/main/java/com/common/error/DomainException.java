package com.common.error;

import lombok.Getter;

import java.util.Map;

@Getter
public abstract class DomainException extends RuntimeException {

    private final ErrorCode errorCode;
    private final Map<String, Object> meta;

    protected DomainException(ErrorCode errorCode, String message, Map<String, Object> meta) {
        super(message != null ? message : errorCode.getDefaultMessage());
        this.errorCode = errorCode;
        this.meta = meta;
    }

    protected DomainException(ErrorCode errorCode, Map<String, Object> meta) {
        this(errorCode, null, meta);
    }
}
