package com.staff_service.api.mapper;

import com.common.mapper.BaseMapper;
import com.staff_service.api.dto.Activity.*;
import com.staff_service.domain.entity.Activity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface ActivityMapper extends BaseMapper {

    @Mapping(target = "id",             qualifiedByName = "baseResolveId")
    @Mapping(target = "displayName",    qualifiedByName = "baseResolveText")
    @Mapping(target = "active",         qualifiedByName = "baseResolveDefaultTrue")
    @Mapping(target = "roleActivities", ignore = true)
    Activity toModel(ActivityReq req);

    @Mapping(target = "displayName",    qualifiedByName = "baseResolveText")
    @Mapping(target = "active",         qualifiedByName = "baseResolveDefaultTrue")
    @Mapping(target = "id",             ignore = true)
    @Mapping(target = "roleActivities", ignore = true)
    void update(@MappingTarget Activity e, ActivityUpdateReq req);

    ActivityRes         toRes       (Activity e);

    ActivityDetailedRes toDetailed  (Activity e);
}
