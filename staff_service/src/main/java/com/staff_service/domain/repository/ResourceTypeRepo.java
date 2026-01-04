package com.staff_service.domain.repository;

import com.common.jpa.BaseStringIdRepository;
import com.common.jpa.NamedRepository;
import com.staff_service.domain.entity.ResourceType;

public interface ResourceTypeRepo extends BaseStringIdRepository<ResourceType>, NamedRepository {

    @Override
    default String name() {
        return "Loại bảng";
    }

    @Override
    default String entity(){return "Resource Type";}

}