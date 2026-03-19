package com.attendance_service.api.mapper;

import com.attendance_service.api.dto.SessionRollStatus.SessionRollStatusReq;
import com.attendance_service.api.dto.SessionRollStatus.SessionRollStatusRes;
import com.attendance_service.domain.entity.SessionRollStatus;
import com.common.mapper.BaseMapper;
import org.mapstruct.InheritConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface SessionRollStatusMapper extends BaseMapper {

    @Mapping(target = "id",                     qualifiedByName = "baseResolveId")
    @Mapping(target = "displayName",            qualifiedByName = "baseResolveText")
    SessionRollStatus toModel(SessionRollStatusReq req);

    SessionRollStatusRes toRes(SessionRollStatus entity);

    @InheritConfiguration(name = "toModel")
    void update(@MappingTarget SessionRollStatus entity, SessionRollStatusReq req);
}
