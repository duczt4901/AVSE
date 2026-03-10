package com.staff_service.domain.repository.specs;

import com.staff_service.api.dto.Staff.StaffFilterReq;
import com.staff_service.domain.entity.enums.StaffStatus;
import com.staff_service.domain.entity.Role;
import com.staff_service.domain.entity.Staff;
import com.staff_service.domain.entity.StaffPermissionGlobal;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.JoinType;
import org.springframework.data.jpa.domain.Specification;

import java.util.List;

public class StaffSpecifications {

    public static Specification<Staff> hasStatusId(StaffStatus status) {
        return (root, query, cb) -> {
            if (status == null || status.getCode().isBlank()) return null;
            return cb.equal(cb.upper(root.get("staffStatus").get("id")), status.getCode().toUpperCase());
        };
    }

//    public static Specification<Staff> hasRoleId(String roleId) {
//        return (root, query, cb) -> {
//            if (roleId == null || roleId.isBlank()) return null;
//            return cb.equal(root.join("roles").get("id"), roleId);
//        };
//    }

    public static Specification<Staff> keywordLike(String keyword) {
        return (root, query, cb) -> {
            if (keyword == null || keyword.isBlank()) return null;
            String like = "%" + keyword.trim().toLowerCase() + "%";
            return cb.or(
                    cb.like(cb.lower(root.get("fullName")), like),
                    cb.like(cb.lower(root.get("email")), like),
                    cb.like(cb.lower(root.get("phone")), like)
            );
        };
    }

//    public static Specification<StaffRes> joinedBetween(LocalDate from, LocalDate to) {
//        return (root, query, cb) -> {
//            if (from == null && to == null) return null;
//            if (from != null && to != null) {
//                return cb.between(root.get("joinedDate"), from, to);
//            } else if (from != null) {
//                return cb.greaterThanOrEqualTo(root.get("joinedDate"), from);
//            } else {
//                return cb.lessThanOrEqualTo(root.get("joinedDate"), to);
//            }
//        };
//    }

    public static Specification<Staff> hasRoles(List<String> roleIds) {
        return (root, query, cb) -> {
            if (roleIds == null || roleIds.isEmpty()) {
                return cb.conjunction();
            }

            Join<Staff, StaffPermissionGlobal> staffRoleJoin = root.join("globalPermissions", JoinType.LEFT);
            Join<StaffPermissionGlobal, Role> roleJoin = staffRoleJoin.join("role", JoinType.LEFT);

            return roleJoin.get("id").in(roleIds);
        };
    }

    public static Specification<Staff> isActive(Boolean active) {
        return (root, query, cb) -> {
            if (active == null) return null;
            return cb.equal(root.get("active"), active);
        };
    }

    public static Specification<Staff> from(StaffFilterReq f) {
        return Specification.allOf(
                hasStatusId(f.getStatus()),
                hasRoles(f.getRoleIds()),
                keywordLike(f.getKeyword()),
                isActive(f.getActive())
        );
    }

//    public static Specification<Staff> from(StaffFilterReq f) {
//        return Specification.allOf(
//                hasStatusId(f.getStatusId()),
//                hasRoleId(f.getRoleId()),
//                keywordLike(f.getKeyword()),
//                joinedBetween(f.getJoinedFrom(), f.getJoinedTo()),
//                isActive(f.getActive())
//        );
//    }
}
