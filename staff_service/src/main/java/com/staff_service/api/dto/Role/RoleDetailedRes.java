package com.staff_service.api.dto.Role;

public record RoleDetailedRes(
        String id,
        String displayName,
        Boolean system,
        Boolean active
) {}
