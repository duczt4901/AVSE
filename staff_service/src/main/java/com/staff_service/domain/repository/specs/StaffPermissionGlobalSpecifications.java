package com.staff_service.domain.repository.specs;

import com.staff_service.api.dto.StaffPermissionGlobal.StaffPermissionGlobalFilterReq;
import com.staff_service.domain.entity.StaffPermissionGlobal;
import org.springframework.data.jpa.domain.Specification;

import java.util.UUID;

public class StaffPermissionGlobalSpecifications {

    public static Specification<StaffPermissionGlobal> hasRoleId(String roleId) {
        return (root, query, cb) -> {
            if (roleId == null || roleId.isBlank()) return null;
            return cb.equal(cb.upper(root.get("role").get("id")), roleId.toUpperCase());
        };
    }

    public static Specification<StaffPermissionGlobal> hasStaffId(UUID staffId) {
        return (root, query, cb) -> {
            if (staffId == null) return null;
            return cb.equal(root.get("staff").get("id"), staffId);
        };
    }

    public static Specification<StaffPermissionGlobal> from(StaffPermissionGlobalFilterReq f) {
        if (f == null) {
            return null;
        }

        UUID staffId = null;

        if (f.getIdentity() != null) {
            staffId = f.getIdentity().id();
        }

        return Specification.allOf(
                hasRoleId(f.getRoleId()),
                hasStaffId(staffId)
        );
    }
}
