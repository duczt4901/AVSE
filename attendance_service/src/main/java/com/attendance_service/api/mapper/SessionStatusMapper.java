package com.attendance_service.api.mapper;

import com.attendance_service.api.dto.SessionStatus.SessionStatusRes;
import com.attendance_service.domain.entity.SessionStatus;
import com.common.mapper.BaseMapper;
import org.mapstruct.InheritConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface SessionStatusMapper extends BaseMapper {

    @Mapping(target = "id",             qualifiedByName = "baseResolveId")
    @Mapping(target = "displayName",    qualifiedByName = "baseResolveText")
    SessionStatus toModel(SessionStatusRes res);

    SessionStatusRes toRes(SessionStatus entity);

    @InheritConfiguration(name = "toModel")
    void update(@MappingTarget SessionStatus entity, SessionStatusRes res);
}
