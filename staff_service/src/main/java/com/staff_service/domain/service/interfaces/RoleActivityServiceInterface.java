package com.staff_service.domain.service.interfaces;

import com.staff_service.api.dto.RoleActivity.*;
import com.staff_service.domain.entity.embedded.RoleActivityEmbeddedId;

import java.util.List;

public interface RoleActivityServiceInterface {

    List<RoleActivityDetailedRes> getAll();

    RoleActivityDetailedRes getByIdDetailed(String key1, String key2);

    RoleActivityRes getById(String key1, String key2);

    RoleActivityRes create(RoleActivityReq req);

//    RoleActivityRes update(RoleActivityReq req);

    String delete(String key1, String key2);

}
