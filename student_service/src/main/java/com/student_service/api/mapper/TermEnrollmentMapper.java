package com.student_service.api.mapper;

import com.common.mapper.BaseMapper;
import com.student_service.api.dto.StudentProfile.StudentIdentity;
import com.student_service.api.dto.TermEnrollment.*;
import com.student_service.domain.entity.TermEnrollment;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface TermEnrollmentMapper extends BaseMapper {

    @Mapping(target = "termEnrollmentStatusTypeId",       source = "termEnrollmentStatusType.id")
    @Mapping(target = "studentProfileId",                 source = "studentProfile.id")
    TermEnrollmentRes toRes(TermEnrollment entity);

    @Mapping(target = "termEnrollmentStatusType",       ignore = true)
    @Mapping(target = "studentProfile",                 ignore = true)
    @Mapping(target = "id",                             ignore = true)
    @Mapping(target = "events",                         ignore = true)
    @Mapping(target = "deferTickets",                   ignore = true)
    TermEnrollment toModel(TermEnrollmentReq req);

    @Mapping(target = "termEnrollmentStatusTypeId", source = "entity.termEnrollmentStatusType.id")
    @Mapping(target = "id",                         source = "entity.id")
    TermEnrollmentDetailedRes toDetailed(TermEnrollment entity, StudentIdentity studentIdentity);

    @Mapping(target = "termEnrollmentStatusType",       ignore = true)
    @Mapping(target = "studentProfile",                 ignore = true)
    @Mapping(target = "id",                             ignore = true)
    @Mapping(target = "events",                         ignore = true)
    @Mapping(target = "deferTickets",                   ignore = true)
    TermEnrollment update(@MappingTarget TermEnrollment entity, TermEnrollmentUpdateReq update);

}
