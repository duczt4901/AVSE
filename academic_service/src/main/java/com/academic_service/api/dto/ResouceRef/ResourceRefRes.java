package com.academic_service.api.dto.ResouceRef;

public record ResourceRefRes(
        Integer id,
        String displayName,
        String url,
        String resourceType,
        Object metadata
) {
}
