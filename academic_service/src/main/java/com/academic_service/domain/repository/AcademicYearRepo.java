package com.academic_service.domain.repository;

import com.academic_service.domain.entity.AcademicYear;
import com.common.jpa.BaseRepository;
import com.common.jpa.NamedRepository;

public interface AcademicYearRepo extends BaseRepository<AcademicYear, Integer>, NamedRepository {

    @Override
    default String name() {
        return "Năm học";
    }

    @Override
    default String entity(){return "Academic Year";}
}
