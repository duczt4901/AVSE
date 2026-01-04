package com.academic_service.domain.repository;

import com.academic_service.domain.entity.Period;
import com.common.jpa.BaseStringIdRepository;
import com.common.jpa.NamedRepository;

public interface PeriodRepo extends BaseStringIdRepository<Period>, NamedRepository {
    @Override
    default String name(){return "Ca học";}

    @Override
    default String entity(){return "Period";}
}
