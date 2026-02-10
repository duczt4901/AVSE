package com.student_service.api.mapper;

import com.common.mapper.BaseMapper;
import com.student_service.api.dto.TermEnrollmentStatusType.TermEnrollmentStatusTypeReq;
import com.student_service.api.dto.TermEnrollmentStatusType.TermEnrollmentStatusTypeRes;
import com.student_service.api.dto.TermEnrollmentStatusType.TermEnrollmentStatusTypeUpdateReq;
import com.student_service.domain.entity.TermEnrollmentStatusType;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface TermEnrollmentStatusTypeMapper extends BaseMapper {

    TermEnrollmentStatusTypeRes toRes(TermEnrollmentStatusType entity);

    @Mapping(target = "toEvents",           ignore = true)
    @Mapping(target = "fromEvents",         ignore = true)
    @Mapping(target = "termEnrollments",    ignore = true)
    @Mapping(target = "id",                 qualifiedByName = "baseResolveId")
    @Mapping(target = "displayName",        qualifiedByName = "baseResolveText")
    TermEnrollmentStatusType toModel(TermEnrollmentStatusTypeReq req);

    @Mapping(target = "id",                 ignore = true)
    @Mapping(target = "toEvents",           ignore = true)
    @Mapping(target = "fromEvents",         ignore = true)
    @Mapping(target = "termEnrollments",    ignore = true)
    @Mapping(target = "displayName",        qualifiedByName = "baseResolveText")
    void update(@MappingTarget TermEnrollmentStatusType entity, TermEnrollmentStatusTypeUpdateReq req);
}
