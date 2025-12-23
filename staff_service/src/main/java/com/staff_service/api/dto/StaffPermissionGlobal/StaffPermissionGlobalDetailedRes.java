package com.staff_service.api.dto.StaffPermissionGlobal;

import com.staff_service.api.dto.Role.RoleRes;
import com.staff_service.api.dto.Staff.IdentityRes;

public record StaffPermissionGlobalDetailedRes (
    RoleRes roleRes,
    IdentityRes identityRes
){}
