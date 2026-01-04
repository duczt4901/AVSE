package com.academic_service.domain.repository;

import com.academic_service.domain.entity.Level;
import com.common.jpa.BaseStringIdRepository;
import com.common.jpa.NamedRepository;

public interface LevelRepo extends BaseStringIdRepository<Level>, NamedRepository {
    @Override
    default String name(){return "Trình độ";}

    @Override
    default String entity(){return "Level";}
}
