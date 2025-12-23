package com.academic_service.domain.repository;

import com.academic_service.domain.entity.SubLevel;
import com.common.jpa.BaseStringIdRepository;
import com.common.jpa.NamedRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SubLevelRepo extends BaseStringIdRepository<SubLevel>, NamedRepository {
    @Override
    default String entityName(){return "Cấp";}
}
