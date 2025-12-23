package com.staff_service.domain.service.interfaces;

import com.staff_service.api.dto.StaffPermissionBinding.*;

import java.util.List;
import java.util.UUID;

public interface StaffPermissionBindingServiceInterface {

    BindingOfAStaffRes findAllByStaffId(UUID staffId);

    List<StaffPermissionBindingRes> getAll();

    List<StaffPermissionBindingDetailedRes> getAllDetailed();

    StaffPermissionBindingDetailedRes create(StaffPermissionBindingReq req);

    StaffPermissionBindingRes getById(UUID id);

    StaffPermissionBindingDetailedRes getByIdDetailed(UUID id);

//    List<StaffPermissionBindingDetailedRes> findAllByStaffId(UUID id);

    StaffPermissionBindingDetailedRes update(UUID id,StaffPermissionBindingReq req);

    String delete(UUID id);
}

