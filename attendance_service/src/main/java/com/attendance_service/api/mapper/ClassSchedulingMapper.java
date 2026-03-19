package com.attendance_service.api.mapper;

import com.attendance_service.api.dto.ClassScheduling.*;
import com.attendance_service.domain.entity.ClassScheduling;
import com.common.mapper.BaseMapper;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface ClassSchedulingMapper extends BaseMapper {

    ClassScheduling toModel(ClassSchedulingReq req);

    ClassSchedulingRes toRes(ClassScheduling entity);

    void update(@MappingTarget ClassScheduling entity, ClassSchedulingReq req);
}
