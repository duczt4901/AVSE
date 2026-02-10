package com.student_service.api.mapper;

import com.student_service.api.dto.Cambridge.*;
import com.student_service.api.dto.StudentProfile.StudentIdentity;
import com.student_service.domain.entity.Cambridge;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface CambridgeMapper{

    @Mapping(target = "id",             ignore = true)
    @Mapping(target = "studentProfile", ignore = true)
    Cambridge toModel (CambridgeReq req);

    @Mapping(target = "studentProfileId", source = "studentProfile.id")
    CambridgeRes toRes(Cambridge entity);

    @Mapping(target = "id",             ignore = true)
    @Mapping(target = "studentProfile", ignore = true)
    void update(@MappingTarget Cambridge entity, CambridgeUpdateReq update);

    @Mapping(target = "id", source = "entity.id")
    CambridgeDetailedRes toDetailed(Cambridge entity, StudentIdentity studentIdentity);

}
