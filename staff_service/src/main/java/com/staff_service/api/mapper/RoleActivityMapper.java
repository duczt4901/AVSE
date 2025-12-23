package com.staff_service.api.mapper;

import com.common.mapper.BaseMapper;
import com.staff_service.api.dto.RoleActivity.*;
import com.staff_service.domain.entity.RoleActivity;
import com.staff_service.domain.entity.embedded.RoleActivityEmbeddedId;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface RoleActivityMapper extends BaseMapper {

    @Mapping(target = "roleId",     qualifiedByName = "baseResolveId")
    @Mapping(target = "activityId", qualifiedByName = "baseResolveId")
    RoleActivityEmbeddedId toId(RoleActivityReq req);

    @Mapping(target = "roleId",     source = "id.roleId")
    @Mapping(target = "activityId", source = "id.activityId")
    RoleActivityRes toRes(RoleActivity entity);


    @Mapping(target = "roleId",                 source = "role.id")
    @Mapping(target = "activityId",             source = "activity.id")
    @Mapping(target = "roleDisplayName",        source = "role.displayName")
    @Mapping(target = "activityDisplayName",    source = "activity.displayName")
    RoleActivityDetailedRes toDetailed (RoleActivity e);
}

