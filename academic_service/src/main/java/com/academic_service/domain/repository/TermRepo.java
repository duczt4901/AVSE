package com.academic_service.domain.repository;

import com.academic_service.domain.entity.Term;
import com.common.jpa.BaseRepository;
import com.common.jpa.NamedRepository;

import java.util.UUID;


public interface TermRepo extends BaseRepository<Term, UUID>, NamedRepository {
    @Override
    default String name(){return "Học kì";}

    @Override
    default String entity(){return "Term";}
}
