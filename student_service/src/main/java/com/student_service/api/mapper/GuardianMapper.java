package com.student_service.api.mapper;

import com.common.mapper.BaseMapper;
import com.student_service.api.dto.Guardian.*;
import com.student_service.api.dto.StudentProfile.StudentIdentity;
import com.student_service.domain.entity.Guardian;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring")
public interface GuardianMapper extends BaseMapper {

    @Mapping(target = "id",                 ignore = true)
    @Mapping(target = "studentProfiles",    ignore = true)
    @Mapping(target = "type",               qualifiedByName = "baseResolveId")
    Guardian toModel(GuardianReq req);

    GuardianRes toRes(Guardian entity);

    @Mapping(target = "id",                 ignore = true)
    @Mapping(target = "studentProfiles",    ignore = true)
    void update(@MappingTarget Guardian entity, GuardianReq req);

    @Mapping(target = "studentProfiles", source = "profiles")
    GuardianDetailedRes toDetailed(Guardian entity, List<StudentIdentity> profiles);
}
