package com.academic_service.api.mapper;

import com.academic_service.api.dto.Room.RoomReq;
import com.academic_service.api.dto.Room.RoomRes;
import com.academic_service.api.dto.Room.RoomUpdateReq;
import com.academic_service.domain.entity.Room;
import com.common.mapper.BaseMapper;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface RoomMapper extends BaseMapper {

    @Mapping(target = "id", qualifiedByName = "baseResolveId")
    @Mapping(target = "displayName", qualifiedByName = "baseResolveText")
    Room toModel(RoomReq req);

    RoomRes toRes(Room entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "displayName", qualifiedByName = "baseResolveText")
    void update(@MappingTarget Room entity, RoomUpdateReq req);
}
