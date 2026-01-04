package com.academic_service.domain.service.interfaces;

import com.academic_service.api.dto.ResouceRef.ResourceRefReq;
import com.academic_service.api.dto.ResouceRef.ResourceRefRes;
import com.academic_service.api.dto.ResouceRef.ResourceRefUpdateReq;

import java.util.List;

public interface ResourceRefServiceInterface {
    List<ResourceRefRes> getAll();

    ResourceRefRes getById(Integer id);

    ResourceRefRes create(ResourceRefReq req);

    ResourceRefRes update(Integer id, ResourceRefUpdateReq update);

    String delete(Integer id);
}