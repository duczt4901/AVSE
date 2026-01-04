package com.academic_service.api.mapper;

import com.academic_service.api.dto.ResouceRef.ResourceRefReq;
import com.academic_service.api.dto.ResouceRef.ResourceRefRes;
import com.academic_service.api.dto.ResouceRef.ResourceRefUpdateReq;
import com.academic_service.domain.entity.ResourceRef;
import com.common.mapper.BaseMapper;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface ResourceRefMapper extends BaseMapper {

    @Mapping(target = "displayName", qualifiedByName = "baseResolveText")
    @Mapping(target = "id", ignore = true)
    ResourceRef toModel(ResourceRefReq req);

    @Mapping(target = "resourceType", source = "resourceType")
    ResourceRefRes toRes(ResourceRef entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "displayName", qualifiedByName = "baseResolveText")
    void update(@MappingTarget ResourceRef entity, ResourceRefUpdateReq req);
}
