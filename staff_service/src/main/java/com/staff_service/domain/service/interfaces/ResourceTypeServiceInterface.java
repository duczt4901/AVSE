package com.staff_service.domain.service.interfaces;

import com.staff_service.api.dto.ResourceType.*;

import java.util.List;

public interface ResourceTypeServiceInterface {

    List<ResourceTypeDetailedRes> getAll();

    ResourceTypeRes getById(String id);

    ResourceTypeDetailedRes getByIdDetailed(String id);

    ResourceTypeDetailedRes create(ResourceTypeReq req);

    ResourceTypeDetailedRes update(String id, ResourceTypeUpdateReq req);

    String delete(String id);

}
