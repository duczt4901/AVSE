package com.attendance_service.api.mapper;

import com.attendance_service.api.dto.ClassSectionStatus.ClassSectionStatusReq;
import com.attendance_service.api.dto.ClassSectionStatus.ClassSectionStatusRes;
import com.attendance_service.domain.entity.ClassSectionStatus;
import com.common.mapper.BaseMapper;
import org.mapstruct.InheritConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface ClassSectionStatusMapper extends BaseMapper {

    @Mapping(target = "id",             qualifiedByName = "baseResolveId")
    @Mapping(target = "displayName",    qualifiedByName = "baseResolveText")
    ClassSectionStatus toModel(ClassSectionStatusReq req);

    ClassSectionStatusRes toRes(ClassSectionStatus entity);

    @InheritConfiguration(name = "toModel")
    void update(@MappingTarget ClassSectionStatus entity, ClassSectionStatusReq req);
}
