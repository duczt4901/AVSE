package com.common.error;

import java.util.Map;

public class BadRequestException extends DomainException {
    public BadRequestException(String message, Map<String, Object> meta) {
        super(ErrorCode.BAD_REQUEST, message, meta);
    }

    public BadRequestException(String message) {
        super(ErrorCode.BAD_REQUEST, message, Map.of());
    }
}
