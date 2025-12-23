package com.staff_service.api.mapper;

import com.common.mapper.MappingResolver;
import com.staff_service.api.dto.Staff.IdentityRes;
import com.staff_service.api.dto.StaffPermissionBinding.*;
import com.staff_service.domain.entity.ResourceType;
import com.staff_service.domain.entity.Role;
import com.staff_service.domain.entity.Staff;
import com.staff_service.domain.entity.StaffPermissionBinding;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring", uses = {RoleMapper.class, ResourceTypeMapper.class })
public interface StaffPermissionBindingMapper {

    @Mapping(target = "id",                 ignore = true)
    @Mapping(target = "staff",              source = "staff")
    @Mapping(target = "role",               source = "role")
    @Mapping(target = "resourceType",       source = "resourceType")
    @Mapping(target = "active",             source = "req.active",  qualifiedByName = "spbResolveDefaultTrue")
    StaffPermissionBinding toModel(
            StaffPermissionBindingReq req,
            Staff staff,
            Role role,
            ResourceType resourceType
    );

    @Mapping(target = "id",                 ignore = true)
    @Mapping(target = "staff.id",           source = "staffId")
    @Mapping(target = "role.id",            source = "roleId",          qualifiedByName = "spbResolveId")
    @Mapping(target = "resourceType.id",    source = "resourceTypeId",  qualifiedByName = "spbResolveId")
    @Mapping(target = "active",                                         qualifiedByName = "spbResolveDefaultTrue")
    void update(@MappingTarget StaffPermissionBinding target, StaffPermissionBindingReq req);

    @Mapping(target = "staffId",        source = "staff.id")
    @Mapping(target = "roleId",         source = "role.id")
    @Mapping(target = "resourceTypeId", source = "resourceType.id")
    StaffPermissionBindingRes toRes(StaffPermissionBinding entity);

    @Mapping(target = "id",             source = "entity.id")
    @Mapping(target = "identityRes",    source = "identityRes")
    @Mapping(target = "role",           source = "entity.role",            qualifiedByName = "roleToRes")
    @Mapping(target = "resourceType",   source = "entity.resourceType",    qualifiedByName = "resourceTypeToRes")
    @Mapping(target = "active",         source = "entity.active")
    StaffPermissionBindingDetailedRes toDetailed(StaffPermissionBinding entity, IdentityRes identityRes);

    BindingOfAStaffRes toBindingOfAStaffRes(
        IdentityRes identityRes,
        List<StaffPermissionBindingRes> staffPermissionBindingRes
    );

    @Named("spbResolveId")
    default String resolveId(String id) {
        return MappingResolver.resolveId(id);
    }

    @Named("spbResolveDefaultTrue")
    default Boolean resolveDefaultTrue(Boolean input) {
        return MappingResolver.resolveDefaultTrue(input);
    }
}



