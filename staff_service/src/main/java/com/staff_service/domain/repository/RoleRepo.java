package com.staff_service.domain.repository;

import com.common.jpa.BaseStringIdRepository;
import com.common.jpa.NamedRepository;
import com.staff_service.domain.entity.Role;

public interface RoleRepo extends BaseStringIdRepository<Role>, NamedRepository {

    @Override
    default String entityName() {
        return "Vai trò";
    }
}
