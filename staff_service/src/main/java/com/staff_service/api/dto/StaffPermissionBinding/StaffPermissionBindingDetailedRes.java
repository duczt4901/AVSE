package com.staff_service.api.dto.StaffPermissionBinding;

import com.staff_service.api.dto.ResourceType.ResourceTypeRes;
import com.staff_service.api.dto.Role.RoleRes;
import com.staff_service.api.dto.Staff.IdentityRes;

import java.time.Instant;
import java.util.UUID;

public record StaffPermissionBindingDetailedRes (
    UUID id,
    IdentityRes identityRes,
    RoleRes role,
    ResourceTypeRes resourceType,
    Long resourceIndexing,
    Boolean active,
    Instant validFrom,
    Instant validTo
){}
