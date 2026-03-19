package com.attendance_service.api.mapper;

import com.attendance_service.api.dto.Event.EventReq;
import com.attendance_service.api.dto.Event.EventRes;
import com.attendance_service.domain.entity.Event;
import com.common.mapper.BaseMapper;
import org.mapstruct.InheritConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface EventMapper extends BaseMapper {

    @Mapping(target = "id",     ignore = true)
    @Mapping(target = "note",   qualifiedByName = "baseResolveText")
    Event toModel(EventReq req);

    EventRes toRes(Event entity);

    @InheritConfiguration(name = "toModel")
    void update(@MappingTarget Event entity, EventReq req);
}
