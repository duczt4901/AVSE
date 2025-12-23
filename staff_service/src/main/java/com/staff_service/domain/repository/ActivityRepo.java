package com.staff_service.domain.repository;

import com.common.jpa.BaseStringIdRepository;
import com.common.jpa.NamedRepository;
import com.staff_service.domain.entity.Activity;

public interface ActivityRepo extends BaseStringIdRepository<Activity>, NamedRepository {

    @Override
    default String entityName() {
        return "Hoạt động";
    }

}
