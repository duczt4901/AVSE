package com.common.error;

import com.common.jpa.NamedRepository;

import java.util.Map;

public class ConflictException extends DomainException {

    public ConflictException(NamedRepository repo, Object id) {
        super(
                ErrorCode.CONFLICT,
                repo.name() + " [" + id + "] đã tồn tại",
                Map.of("name",repo.name(),"entity", repo.entity(), "id", id)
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

