package com.attendance_service.api.mapper;

import com.attendance_service.domain.entity.StudentSessionRoll;
import com.attendance_service.api.dto.StudentSessionRoll.*;
import com.common.mapper.BaseMapper;
import org.mapstruct.InheritConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface StudentSessionRollMapper extends BaseMapper {

    @Mapping(target = "id",                 ignore = true)
    @Mapping(target = "sessionRollStatus",  ignore = true)
    @Mapping(target = "session",            ignore = true)
    @Mapping(target = "makeupSession",      ignore = true)
    @Mapping(target = "note",               qualifiedByName = "baseResolveText")
    StudentSessionRoll toModel(StudentSessionRollReq req);

    @Mapping(target = "sessionRollStatusId",    source = "sessionRollStatus.id")
    @Mapping(target = "sessionId",              source = "session.id")
    @Mapping(target = "makeupSessionId",        source = "makeupSession.id")
    StudentSessionRollRes toRes(StudentSessionRoll entity);

    @InheritConfiguration(name = "toModel")
    void update(@MappingTarget StudentSessionRoll entity, StudentSessionRollReq req);
}
