package com.staff_service.domain.repository;

import com.common.error.ConflictException;
import com.common.error.ErrorCode;
import com.common.jpa.BaseRepository;
import com.common.jpa.NamedRepository;
import com.staff_service.api.dto.Staff.IdentityRes;
import com.staff_service.api.dto.StaffPermissionBinding.StaffPermissionBindingDetailedRes;
import com.staff_service.domain.entity.StaffPermissionBinding;

import java.util.List;
import java.util.Map;
import java.util.UUID;

public interface StaffPermissionBindingRepo extends BaseRepository<StaffPermissionBinding, UUID>, NamedRepository {

    @Override
    default String name() {
        return "Phân quyền";
    }

    @Override
    default String entity(){return "Staff Permission Binding";}

    List<StaffPermissionBinding> findAllByStaffId(UUID staffId);

    boolean existsByStaff_IdAndRole_IdAndResourceType_IdAndResourceIndexing(
            UUID staffId,
            String roleId,
            String resourceTypeId,
            Long resourceIndexing
    );

    StaffPermissionBinding findByStaff_IdAndRole_IdAndResourceType_IdAndResourceIndexing(
            UUID staffId,
            String roleId,
            String resourceTypeId,
            Long resourceIndexing
    );

    default void uniqueCheck(IdentityRes i, String roleId, String resourceTypeId, Long resourceIndexing) {
        if (existsByStaff_IdAndRole_IdAndResourceType_IdAndResourceIndexing(
                i.id(),
                roleId,
                resourceTypeId,
                resourceIndexing
            )
        ) {
            StaffPermissionBinding e = findByStaff_IdAndRole_IdAndResourceType_IdAndResourceIndexing(
                    i.id(),
                    roleId,
                    resourceTypeId,
                    resourceIndexing );

            Map<String, Object> meta = Map.of(
                "id", e.getId(),
                "staffId", i.id(),
                "fullName", i.fullName(),
                "englishName", i.englishName(),
                "resourceTypeId", e.getResourceType().getId(),
                "resourceIndexing", e.getResourceIndexing(),
                "roleId", e.getRole().getId()
        );

            // 2) Quăng ConflictException với ErrorCode & meta
            throw new ConflictException(
                    ErrorCode.UNIQUE_VIOLATION,
                    meta
            );
        }
    }

}
