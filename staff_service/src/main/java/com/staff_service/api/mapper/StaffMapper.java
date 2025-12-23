package com.staff_service.api.mapper;

import com.common.mapper.BaseMapper;
import com.staff_service.api.dto.Staff.*;
import com.staff_service.domain.entity.Enums.StaffStatus;
import com.staff_service.domain.entity.Staff;
import com.staff_service.domain.entity.StaffPermissionGlobal;
import org.mapstruct.*;

import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface StaffMapper extends BaseMapper{

    // Create entity từ req
    @Mapping(target = "fullName",           qualifiedByName = "baseResolveText")
    @Mapping(target = "englishName",        qualifiedByName = "baseResolveText")
    @Mapping(target = "email",              qualifiedByName = "baseResolveEmail")
    @Mapping(target = "phone",              qualifiedByName = "baseResolvePhone")
    @Mapping(target = "address",            qualifiedByName = "baseResolveText")
    @Mapping(target = "birthday",           source = "birthday")
    @Mapping(target = "id",                 ignore = true)
    @Mapping(target = "permissionBindings", ignore = true)
    @Mapping(target = "globalPermissions",  ignore = true)
    @Mapping(target = "status",             expression = "java(StaffStatus.safeFromCode(req.getStatus()))")
    Staff toModel(StaffReq req);


    // Entity -> Response
    @Mapping(target = "statusCode",       source = "status.code")
    StaffRes toRes(Staff e);

    @Mapping(target = "id",                 ignore = true)
    @Mapping(target = "permissionBindings", ignore = true)
    @Mapping(target = "globalPermissions",  ignore = true)
    void update(@MappingTarget Staff target, StaffUpdateReq req);

    @Mapping(target = "roles", expression = "java(mapRoles(e.getGlobalPermissions()))")
    StaffDetailedRes toDetailed(Staff e);

    IdentityRes toIdentityRes(Staff e);

    @Named("staffStatusToCode")
    default String staffStatusToCode(StaffStatus status) {
        return status != null ? status.getCode() : null;
    }

    @Named("codeToStaffStatus")
    default StaffStatus codeToStaffStatus(String code) {
        return StaffStatus.safeFromCode(code);
    }

    default Set<String> mapRoles(Set<StaffPermissionGlobal> globals) {
        if (globals == null || globals.isEmpty()) {
            return Set.of();
        }

        return globals.stream()
                .map(spg -> spg.getRole() == null ? null : spg.getRole().getId())
                .filter(Objects::nonNull)
                .collect(Collectors.toSet());
    }
}