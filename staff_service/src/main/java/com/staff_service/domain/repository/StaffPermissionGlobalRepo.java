package com.staff_service.domain.repository;

import com.common.jpa.BaseEmbeddedIdRepository;
import com.common.jpa.NamedRepository;
import com.staff_service.domain.entity.StaffPermissionGlobal;
import com.staff_service.domain.entity.embedded.StaffPermissionGlobalEmbeddedId;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface StaffPermissionGlobalRepo extends
        BaseEmbeddedIdRepository<StaffPermissionGlobal, StaffPermissionGlobalEmbeddedId>,
        NamedRepository,
        JpaSpecificationExecutor<StaffPermissionGlobal> {

    @Override
    default String name() {
        return "Quyền truy cập";
    }

    @Override
    default String entity(){return "Staff Permission Global";}

    @Query("select spg from StaffPermissionGlobal spg join fetch spg.staff s join fetch spg.role r")
    List<StaffPermissionGlobal> findAllWithStaffAndRole();


    @Override
    default String buildExistsMessage(StaffPermissionGlobalEmbeddedId id) {
        return "[%s] đã có quyền truy cập [%s]."
                .formatted(id.getStaffId(), id.getRoleId());
    }

    @Override
    default String buildNotFoundMessage(StaffPermissionGlobalEmbeddedId id) {
        return "[%s] không có quyền truy cập tới [%s]."
                .formatted(id.getStaffId(), id.getRoleId());
    }
}
