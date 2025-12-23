package com.staff_service.api.mapper;

import com.common.mapper.BaseMapper;
import com.common.mapper.MappingResolver;
import com.staff_service.api.dto.Role.RoleRes;
import com.staff_service.api.dto.Staff.IdentityRes;
import com.staff_service.api.dto.StaffPermissionGlobal.*;
import com.staff_service.domain.entity.Role;
import com.staff_service.domain.entity.StaffPermissionGlobal;
import com.staff_service.domain.entity.embedded.StaffPermissionGlobalEmbeddedId;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import java.util.UUID;

@Mapper(
    componentModel = "spring",
    uses = { StaffMapper.class, RoleMapper.class}
)
public interface StaffPermissionGlobalMapper {

    @Mapping(target = "roleId",     source = "roleId",      qualifiedByName = "spgResolveId")
    @Mapping(target = "staffId",    source = "staffId")
    StaffPermissionGlobalEmbeddedId toId(String roleId, UUID staffId);

    @Mapping(target = "roleId",  source = "id.roleId",  qualifiedByName = "spgResolveId")
    @Mapping(target = "staffId", source = "id.staffId")
    StaffPermissionGlobalRes toRes(StaffPermissionGlobal e);

    StaffPermissionGlobalDetailedRes toDetailed(RoleRes roleRes, IdentityRes identityRes);

    @Named("spgResolveId")
    default String resolveId(String id) {
        return MappingResolver.resolveId(id);
    }
}
