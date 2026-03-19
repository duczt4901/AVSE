package com.attendance_service.domain.repository;

import com.attendance_service.domain.entity.ClassSection;
import com.common.jpa.BaseRepository;
import com.common.jpa.NamedRepository;
import java.util.UUID;

public interface ClassSectionRepo extends BaseRepository<ClassSection, UUID>, NamedRepository {

    @Override
    default String name() {
        return "Lớp học phần";
    }

    @Override
    default String entity() {
        return "Class Section";
    }
}