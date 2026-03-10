package com.student_service.api.mapper;

import com.common.mapper.BaseMapper;
import com.student_service.api.dto.TermEnrollmentEvent.TermEnrollmentEventReq;
import com.student_service.api.dto.TermEnrollmentEvent.TermEnrollmentEventRes;
import com.student_service.domain.entity.TermEnrollmentEvent;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface TermEnrollmentEventMapper extends BaseMapper {

    @Mapping(target = "id",                     ignore = true)
    @Mapping(target = "termEnrollment",         ignore = true)
    @Mapping(target = "fromStatusType",         ignore = true)
    @Mapping(target = "toStatusType",           ignore = true)
    @Mapping(target = "deferTicket",            ignore = true)
    TermEnrollmentEvent toModel(TermEnrollmentEventReq req);

    @Mapping(target = "toStatusTypeId",     source = "e.fromStatusType.id")
    @Mapping(target = "termEnrollmentId",   source = "e.termEnrollment.id")
    @Mapping(target = "fromStatusTypeId",   source = "e.fromStatusType.id")
    @Mapping(target = "deferTicket",        source = "e.deferTicket.id")
    TermEnrollmentEventRes toRes(TermEnrollmentEvent e);

    @Mapping(target = "id",                     ignore = true)
    @Mapping(target = "termEnrollment",         ignore = true)
    @Mapping(target = "fromStatusType",         ignore = true)
    @Mapping(target = "toStatusType",           ignore = true)
    @Mapping(target = "deferTicket",            ignore = true)
    TermEnrollmentEvent update(@MappingTarget TermEnrollmentEvent e, TermEnrollmentEventReq req);
}
