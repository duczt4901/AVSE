package com.academic_service.domain.repository;

import com.academic_service.domain.entity.ResourceRef;
import com.common.jpa.BaseRepository;
import com.common.jpa.NamedRepository;

public interface ResourceRefRepo extends BaseRepository<ResourceRef, Integer>, NamedRepository {
    @Override
    default String name(){return "Tài liệu";}

    @Override
    default String entity(){return "Resource Ref";}
}
