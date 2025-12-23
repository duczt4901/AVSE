package com.staff_service.api.mapper;

import com.common.mapper.BaseMapper;
import com.staff_service.api.dto.Role.*;
import com.staff_service.domain.entity.Role;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.Named;

@Mapper(componentModel = "spring")
public interface RoleMapper extends BaseMapper {

    RoleDetailedRes toDetailed(Role e);

    @Named("roleToRes")
    RoleRes toRes(Role e);

    @Mapping(target = "id",                 qualifiedByName = "baseResolveId")
    @Mapping(target = "displayName",        qualifiedByName = "baseResolveText")
    @Mapping(target = "active",             qualifiedByName = "baseResolveDefaultTrue")
    @Mapping(target = "system",             qualifiedByName = "baseResolveDefaultFalse")
    @Mapping(target = "roleActivities",     ignore = true)
    @Mapping(target = "permissionBindings", ignore = true)
    @Mapping(target = "globalPermissions",  ignore = true)
    Role toModel(RoleReq req);


    @Mapping(target = "displayName",        qualifiedByName = "baseResolveText")
    @Mapping(target = "active",             qualifiedByName = "baseResolveDefaultTrue")
    @Mapping(target = "id",                 ignore = true)
    @Mapping(target = "system",             ignore = true)
    @Mapping(target = "roleActivities",     ignore = true)
    @Mapping(target = "permissionBindings", ignore = true)
    @Mapping(target = "globalPermissions",  ignore = true)
    void update(@MappingTarget Role entity, RoleUpdateReq req);

}
