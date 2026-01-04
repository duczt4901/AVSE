package com.academic_service.domain.repository;

import com.academic_service.domain.entity.Syllabus;
import com.common.jpa.BaseRepository;
import com.common.jpa.NamedRepository;

import java.util.UUID;

public interface SyllabusRepo extends BaseRepository<Syllabus, UUID>, NamedRepository {
    @Override
    default String name(){return "Giáo trình";}

    @Override
    default String entity(){return "Syllabus";}
}
