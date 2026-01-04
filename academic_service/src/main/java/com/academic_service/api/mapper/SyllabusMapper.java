package com.academic_service.api.mapper;

import com.academic_service.api.dto.Syllabus.SyllabusReq;
import com.academic_service.api.dto.Syllabus.SyllabusRes;
import com.academic_service.api.dto.Syllabus.SyllabusUpdateReq;
import com.academic_service.domain.entity.Syllabus;
import com.common.mapper.BaseMapper;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface SyllabusMapper extends BaseMapper {

    @Mapping(target = "course", ignore = true)
    @Mapping(target = "courseId", ignore = true)
    @Mapping(target = "title", qualifiedByName = "baseResolveText")
    Syllabus toModel(SyllabusReq req);

    @Mapping(target = "status", source = "status")
    SyllabusRes toRes(Syllabus entity);

    @Mapping(target = "course", ignore = true)
    @Mapping(target = "courseId", ignore = true)
    @Mapping(target = "title", qualifiedByName = "baseResolveText")
    void update(@MappingTarget Syllabus entity, SyllabusUpdateReq req);
}
