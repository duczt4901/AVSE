package com.attendance_service.api.mapper;

import com.attendance_service.api.dto.ClassSection.ClassSectionReq;
import com.attendance_service.api.dto.ClassSection.ClassSectionRes;
import com.attendance_service.domain.entity.ClassSection;
import com.common.mapper.BaseMapper;
import org.mapstruct.InheritConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface ClassSectionMapper extends BaseMapper {
    @Mapping(target = "id",                 ignore = true)
    @Mapping(target = "classSectionStatus", ignore = true)
    @Mapping(target = "note",               qualifiedByName = "baseResolveText")
    ClassSection toModel(ClassSectionReq req);

    @Mapping(target = "classSectionStatusId", source = "classSectionStatus.id")
    ClassSectionRes toRes(ClassSection entity);

    @InheritConfiguration(name = "toModel")
    void update(@MappingTarget ClassSection entity, ClassSectionReq req);
}
