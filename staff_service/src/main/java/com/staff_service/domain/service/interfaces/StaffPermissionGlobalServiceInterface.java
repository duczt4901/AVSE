package com.staff_service.domain.service.interfaces;

import com.common.api.PageResponse;
import com.staff_service.api.dto.Role.RoleRes;
import com.staff_service.api.dto.Staff.IdentityRes;
import com.staff_service.api.dto.StaffPermissionGlobal.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

public interface StaffPermissionGlobalServiceInterface {

    List<StaffPermissionGlobalDetailedByStaffRes> getAllRoleOfStaffs();

    List<StaffPermissionGlobalDetailedByRoleRes> getAllStaffOfRoles();

    PageResponse<StaffPermissionGlobalDetailedRes> filter(StaffPermissionGlobalFilterReq filter);

    List<StaffPermissionGlobalDetailedRes> getAll();

    StaffPermissionGlobalDetailedRes getByIdDetailed(String key1, UUID key2);

    StaffPermissionGlobalRes getById(String key1, UUID key2);

    StaffPermissionGlobalDetailedRes create(StaffPermissionGlobalReq req);

    String delete(String key1, UUID key2);

}
