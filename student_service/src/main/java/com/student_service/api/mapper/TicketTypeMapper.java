package com.student_service.api.mapper;

import com.common.mapper.BaseMapper;
import com.student_service.api.dto.TicketType.TicketTypeReq;
import com.student_service.api.dto.TicketType.TicketTypeRes;
import com.student_service.api.dto.TicketType.TicketTypeUpdateReq;
import com.student_service.domain.entity.TicketType;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface TicketTypeMapper extends BaseMapper {

    @Mapping(target = "id",             qualifiedByName = "baseResolveId")
    @Mapping(target = "displayName",    qualifiedByName = "baseResolveText")
    @Mapping(target = "deferTickets",   ignore = true)
    TicketType toModel(TicketTypeReq req);

    TicketTypeRes toRes(TicketType entity);

    @Mapping(target = "id",             ignore = true)
    @Mapping(target = "displayName",    qualifiedByName = "baseResolveText")
    @Mapping(target = "deferTickets",   ignore = true)
    void update(@MappingTarget TicketType entity, TicketTypeUpdateReq req);
}
