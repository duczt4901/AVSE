package com.attendance_service.api.mapper;

import com.attendance_service.api.dto.Session.SessionReq;
import com.attendance_service.api.dto.Session.SessionRes;
import com.attendance_service.domain.entity.Session;
import com.common.mapper.BaseMapper;
import org.mapstruct.InheritConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface SessionMapper extends BaseMapper {

    @Mapping(target = "id",             ignore = true)
    @Mapping(target = "schedule",       ignore = true)
    @Mapping(target = "makeupSession",  ignore = true)
    @Mapping(target = "classSection",   ignore = true)
    @Mapping(target = "sessionStatus",  ignore = true)
    Session toModel (SessionReq req);

    @Mapping(target = "scheduleId",      source = "schedule.id")
    @Mapping(target = "makeupSessionId", source = "makeupSession.id")
    @Mapping(target = "classSectionId",  source = "classSection.id")
    @Mapping(target = "sessionStatusId", source = "sessionStatus.id")
    SessionRes toRes (Session entity);

    @InheritConfiguration(name = "toModel")
    void update (@MappingTarget Session entity, SessionReq req);
}
