package com.academic_service.api.mapper;

import com.academic_service.api.dto.SyllabusItem.SyllabusItemReq;
import com.academic_service.api.dto.SyllabusItem.SyllabusItemRes;
import com.academic_service.api.dto.SyllabusItem.SyllabusItemUpdateReq;
import com.academic_service.domain.entity.SyllabusItem;
import com.common.mapper.BaseMapper;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface SyllabusItemMapper extends BaseMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "syllabus", ignore = true)
    @Mapping(target = "resource", ignore = true)
    @Mapping(target = "displayName", qualifiedByName = "baseResolveText")
    SyllabusItem toModel(SyllabusItemReq req);

    @Mapping(target = "syllabusId", source = "syllabus.courseId")
    @Mapping(target = "resourceRefId", source = "resource.id")
    SyllabusItemRes toRes(SyllabusItem entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "syllabus", ignore = true)
    @Mapping(target = "resource", ignore = true)
    @Mapping(target = "displayName", qualifiedByName = "baseResolveText")
    void update(@MappingTarget SyllabusItem entity, SyllabusItemUpdateReq req);
}
