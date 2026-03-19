package com.attendance_service.api.mapper;

import com.common.mapper.BaseMapper;
import com.attendance_service.domain.entity.TeacherSessionRoll;
import com.attendance_service.api.dto.TeacherSessionRoll.*;
import org.mapstruct.InheritConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface TeacherSessionRollMapper extends BaseMapper {

    @Mapping(target = "id",                 ignore = true)
    @Mapping(target = "sessionRollStatus",  ignore = true)
    @Mapping(target = "session",            ignore = true)
    @Mapping(target = "note",               qualifiedByName = "baseResolveText")
    TeacherSessionRoll toModel(TeacherSessionRollReq req);

    @Mapping(target = "sessionRollStatusId",    source = "sessionRollStatus.id")
    @Mapping(target = "sessionId",              source = "session.id")
    TeacherSessionRollRes toRes(TeacherSessionRoll entity);

    @InheritConfiguration(name = "toModel")
    void update(@MappingTarget TeacherSessionRoll entity, TeacherSessionRollReq req);
}
