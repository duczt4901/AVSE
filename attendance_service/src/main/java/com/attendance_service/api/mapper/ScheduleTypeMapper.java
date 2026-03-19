package com.attendance_service.api.mapper;

import com.attendance_service.api.dto.ScheduleType.*;
import com.attendance_service.domain.entity.ScheduleType;
import com.common.mapper.BaseMapper;
import org.mapstruct.InheritConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface ScheduleTypeMapper extends BaseMapper {

    @Mapping(target = "id",                 qualifiedByName = "baseResolveId")
    @Mapping(target = "displayName",        qualifiedByName = "baseResolveText")
    ScheduleType toModel(ScheduleTypeReq req);

    ScheduleTypeRes toRes(ScheduleType entity);

    @InheritConfiguration(name = "toModel")
    void update(@MappingTarget ScheduleType entity, ScheduleTypeReq req);
}
