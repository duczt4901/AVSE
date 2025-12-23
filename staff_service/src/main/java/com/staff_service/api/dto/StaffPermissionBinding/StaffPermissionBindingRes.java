package com.staff_service.api.dto.StaffPermissionBinding;

import java.time.Instant;
import java.util.UUID;

public record StaffPermissionBindingRes (
    UUID staffId,
    String roleId,
    String resourceTypeId,
    Long resourceIndexing,
    Boolean active,
    Instant validFrom,
    Instant validTo
){}

