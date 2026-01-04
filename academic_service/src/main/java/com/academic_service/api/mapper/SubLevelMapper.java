package com.academic_service.api.mapper;

import com.academic_service.api.dto.SubLevel.SubLevelReq;
import com.academic_service.api.dto.SubLevel.SubLevelRes;
import com.academic_service.api.dto.SubLevel.SubLevelUpdateReq;
import com.academic_service.domain.entity.SubLevel;
import com.common.mapper.BaseMapper;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface SubLevelMapper extends BaseMapper {
    @Mapping(target = "id",             qualifiedByName = "baseResolveId")
    @Mapping(target = "displayName",    qualifiedByName = "baseResolveText")
    @Mapping(target = "level",          ignore = true)
    SubLevel toModel(SubLevelReq req);

    @Mapping(target = "levelId",        source = "level.id")
    SubLevelRes toRes(SubLevel entity);

    @Mapping(target = "level", ignore = true)
    @Mapping(target = "id", ignore = true)
    void update(@MappingTarget SubLevel entity, SubLevelUpdateReq update);
}
