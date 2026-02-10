package com.student_service.api.mapper;

import com.common.mapper.BaseMapper;
import com.student_service.api.dto.StudentProfile.StudentIdentity;
import com.student_service.api.dto.StudentProfile.StudentProfileReq;
import com.student_service.api.dto.StudentProfile.StudentProfileRes;
import com.student_service.domain.entity.Guardian;
import com.student_service.domain.entity.StudentProfile;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface StudentProfileMapper extends BaseMapper {

    @Mapping(target = "id",             ignore = true)
    @Mapping(target = "guardian",       ignore = true)
    @Mapping(target = "fullName",       qualifiedByName = "baseResolveText")
    @Mapping(target = "englishName",    qualifiedByName = "baseResolveText")
    @Mapping(target = "note",           qualifiedByName = "baseResolveText")
    StudentProfile toModel(StudentProfileReq req);

    @Mapping(target = "guardianId", source = "guardian.id")
    StudentProfileRes toRes(StudentProfile entity);

    @Mapping(target = "id",             ignore = true)
    @Mapping(target = "guardian",       ignore = true)
    @Mapping(target = "fullName",       qualifiedByName = "baseResolveText")
    @Mapping(target = "englishName",    qualifiedByName = "baseResolveText")
    @Mapping(target = "note",           qualifiedByName = "baseResolveText")
    void update(@MappingTarget StudentProfile entity, StudentProfileReq req);

    StudentIdentity toIdentity(StudentProfile entity);
}
