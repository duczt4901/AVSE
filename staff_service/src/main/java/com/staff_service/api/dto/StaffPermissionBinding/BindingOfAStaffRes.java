package com.staff_service.api.dto.StaffPermissionBinding;
import com.staff_service.api.dto.Staff.IdentityRes;

import java.util.List;

public record BindingOfAStaffRes (
    IdentityRes identityRes,
    List<StaffPermissionBindingRes> staffPermissionBindingRes
){ }
