package com.common.error;

import com.common.jpa.NamedRepository;

import java.util.Map;

public class NotFoundException extends DomainException {
    public NotFoundException(NamedRepository repo, Object id) {
        super(ErrorCode.NOT_FOUND,
                repo.name() + " [" + id + "] không tồn tại",
                Map.of("entity", repo.entity(), "id", id
        ));
    }

    public NotFoundException(String message) {
        super(ErrorCode.NOT_FOUND, message, Map.of());
    }
}
