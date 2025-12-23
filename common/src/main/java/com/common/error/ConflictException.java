package com.common.error;

import java.util.Map;

public class ConflictException extends DomainException {

    public ConflictException(String entity, Object id) {
        super(
                ErrorCode.CONFLICT,
                entity + " [" + id + "] đã tồn tại",
                Map.of("entity", entity, "id", id)
        );
    }

    public ConflictException(String message) {
        super(ErrorCode.CONFLICT, message, Map.of());
    }

    public ConflictException(ErrorCode code, Map<String, Object> meta) {
        super(code, code.getDefaultMessage(), meta);
    }

    public ConflictException(ErrorCode code, String entity, Map<String, Object> meta) {
        super(code, entity, meta);
    }
}

