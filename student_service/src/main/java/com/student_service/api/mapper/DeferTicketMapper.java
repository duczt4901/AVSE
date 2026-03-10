package com.student_service.api.mapper;

import com.common.mapper.BaseMapper;
import com.student_service.api.dto.DeferTicket.DeferTicketDetailedRes;
import com.student_service.api.dto.DeferTicket.DeferTicketReq;
import com.student_service.api.dto.DeferTicket.DeferTicketRes;
import com.student_service.api.dto.DeferTicket.DeferTicketUpdateReq;
import com.student_service.domain.entity.DeferTicket;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface DeferTicketMapper extends BaseMapper {

    @Mapping(target = "ticketTypeId",       source = "entity.ticketType.id")
    @Mapping(target = "termEnrollmentId",   source = "entity.termEnrollment.id")
    DeferTicketRes toRes(DeferTicket entity);

    @Mapping(target = "id",                 ignore = true)
    @Mapping(target = "ticketType",         ignore = true)
    @Mapping(target = "termEnrollment",     ignore = true)
    DeferTicket toModel(DeferTicketReq req);

    @Mapping(target = "ticketTypeId",       source = "entity.ticketType.id")
    @Mapping(target = "termEnrollmentId",   source = "entity.termEnrollment.id")
    DeferTicketDetailedRes toDetailed(DeferTicket entity);

    @Mapping(target = "id",                 ignore = true)
    @Mapping(target = "ticketType",         ignore = true)
    @Mapping(target = "termEnrollment",     ignore = true)
    void update(@MappingTarget DeferTicket entity, DeferTicketUpdateReq req);
}
