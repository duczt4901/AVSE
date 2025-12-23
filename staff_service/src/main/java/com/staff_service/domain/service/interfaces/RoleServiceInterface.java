package com.staff_service.domain.service.interfaces;

import com.staff_service.api.dto.Role.*;

import java.util.List;

public interface RoleServiceInterface {

    List<RoleRes> getAll();

    RoleRes getById(String id);

    RoleDetailedRes getByIdDetailed(String id);

    RoleDetailedRes create(RoleReq req);

    RoleDetailedRes update(String id, RoleUpdateReq req);

    String delete(String id);

}
