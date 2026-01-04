package com.academic_service.domain.repository;

import com.academic_service.domain.entity.SyllabusItem;
import com.common.jpa.BaseRepository;
import com.common.jpa.NamedRepository;

import java.util.UUID;

public interface SyllabusItemRepo extends BaseRepository<SyllabusItem, UUID>, NamedRepository {
    @Override
    default String name(){return "Chương";}

    @Override
    default String entity(){return "Syllabus Item";}
}
