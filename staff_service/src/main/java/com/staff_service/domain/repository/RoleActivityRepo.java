package com.staff_service.domain.repository;

import com.common.jpa.BaseEmbeddedIdRepository;
import com.common.jpa.NamedRepository;
import com.staff_service.domain.entity.RoleActivity;
import com.staff_service.domain.entity.embedded.RoleActivityEmbeddedId;
import org.springframework.stereotype.Repository;

@Repository
public interface RoleActivityRepo extends BaseEmbeddedIdRepository<RoleActivity, RoleActivityEmbeddedId>, NamedRepository {

    @Override
    default String name() {
        return "Chức năng";
    }

    @Override
    default String entity(){return "Role Activity";}

    @Override
    default String buildExistsMessage(RoleActivityEmbeddedId id) {
        return "[%s] đã có quyền truy cập [%s]."
                .formatted(id.getRoleId(), id.getActivityId());
    }

    @Override
    default String buildNotFoundMessage(RoleActivityEmbeddedId id) {
        return "[%s] không có quyền truy cập tới [%s]."
                .formatted(id.getRoleId(), id.getActivityId());
    }
}