package com.attendance_service.api.mapper;

import com.attendance_service.api.dto.Schedule.ScheduleReq;
import com.attendance_service.api.dto.Schedule.ScheduleRes;
import com.attendance_service.domain.entity.Schedule;
import com.common.mapper.BaseMapper;
import org.mapstruct.InheritConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface ScheduleMapper extends BaseMapper {

    @Mapping(target = "id",             ignore = true)
    @Mapping(target = "sessions",       ignore = true)
    @Mapping(target = "scheduleType",   ignore = true)
    @Mapping(target = "event",          ignore = true)
    @Mapping(target = "note",           qualifiedByName = "baseResolveText")
    Schedule toModel (ScheduleReq req);

    @Mapping(target = "scheduleTypeId", source = "entity.scheduleType.id")
    @Mapping(target = "eventId",        source = "entity.event.id")
    ScheduleRes toRes (Schedule entity);

    @InheritConfiguration(name = "toModel")
    void update(@MappingTarget Schedule entity, ScheduleReq req);
}
