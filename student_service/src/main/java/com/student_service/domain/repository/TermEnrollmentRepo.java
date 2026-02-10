package com.student_service.domain.repository;

import com.common.jpa.BaseRepository;
import com.common.jpa.NamedRepository;
import com.student_service.domain.entity.TermEnrollment;

import java.util.UUID;

public interface TermEnrollmentRepo extends BaseRepository<TermEnrollment, UUID>, NamedRepository {

    @Override
    default String name(){
        return "Ghi danh kỳ học";
    }

    @Override
    default String entity(){
        return "Term Enrollment";
    };
}
