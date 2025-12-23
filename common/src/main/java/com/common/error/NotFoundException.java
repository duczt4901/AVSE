package com.common.error;

import java.util.Map;

public class NotFoundException extends DomainException {
    public NotFoundException(String entity, Object id) {
        super(ErrorCode.NOT_FOUND,
                entity + " [" + id + "] không tồn tại",
                Map.of("entity", entity, "id", id
        ));
    }

    public NotFoundException(String message) {
        super(ErrorCode.NOT_FOUND, message, Map.of());
    }
}
