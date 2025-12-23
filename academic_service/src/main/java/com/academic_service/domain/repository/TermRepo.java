package com.academic_service.domain.repository;

import com.academic_service.domain.entity.Term;
import com.common.jpa.BaseStringIdRepository;
import com.common.jpa.NamedRepository;


public interface TermRepo extends BaseStringIdRepository<Term>, NamedRepository {
    @Override
    default String entityName(){return "Học kì";}
}
