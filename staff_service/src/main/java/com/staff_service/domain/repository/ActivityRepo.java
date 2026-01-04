package com.staff_service.domain.repository;

import com.staff_service.domain.entity.Activity;
import com.common.jpa.BaseStringIdRepository;
import com.common.jpa.NamedRepository;

public interface ActivityRepo extends BaseStringIdRepository<Activity>, NamedRepository {
    @Override
    default String name() {
        return "Hoạt động";
    }

    @Override
    default String entity(){return "Activity";}
}
