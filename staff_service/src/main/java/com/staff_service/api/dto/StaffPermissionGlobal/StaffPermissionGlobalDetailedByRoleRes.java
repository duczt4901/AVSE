package com.staff_service.api.dto.StaffPermissionGlobal;

import com.staff_service.api.dto.Role.RoleRes;
import com.staff_service.api.dto.Staff.IdentityRes;

import java.util.Set;

public record StaffPermissionGlobalDetailedByRoleRes (
        RoleRes role,
        Set<IdentityRes> identities
){}
