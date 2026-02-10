package com.academic_service.api.mapper;

import com.academic_service.api.dto.Level.LevelReq;
import com.academic_service.api.dto.Level.LevelRes;
import com.academic_service.api.dto.Level.LevelUpdateReq;
import com.academic_service.domain.entity.Level;
import com.common.mapper.BaseMapper;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface LevelMapper extends BaseMapper {

    @Mapping(target = "subLevels", ignore = true)
    @Mapping(target = "id", qualifiedByName = "baseResolveId")
    @Mapping(target = "displayName", qualifiedByName = "baseResolveText")
    Level toModel(LevelReq req);

    LevelRes toRes(Level entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "displayName", qualifiedByName = "baseResolveText")
    @Mapping(target = "subLevels", ignore = true)
    void update(@MappingTarget Level entity, LevelUpdateReq req);
}
