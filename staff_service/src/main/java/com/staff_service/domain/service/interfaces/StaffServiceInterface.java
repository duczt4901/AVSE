package com.staff_service.domain.service.interfaces;

import com.common.api.PageResponse;
import com.staff_service.api.dto.Staff.*;

import java.util.List;
import java.util.UUID;

public interface StaffServiceInterface {

    PageResponse<StaffRes> filter(StaffFilterReq filter);

//    List<StaffRes> getAll();

    IdentityRes getIdentity(UUID id);

    StaffDetailedRes getByIdDetailed(UUID id);

    StaffRes getById(UUID id);

    StaffDetailedRes create(StaffReq req);

    StaffDetailedRes update(UUID id, StaffUpdateReq req);

    String delete(UUID id);
}
