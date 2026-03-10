package com.student_service.domain.repository;

import com.common.jpa.BaseRepository;
import com.common.jpa.NamedRepository;
import com.student_service.domain.entity.TermEnrollmentEvent;

import java.util.UUID;

public interface TermEnrollmentEventRepo extends BaseRepository<TermEnrollmentEvent, UUID>, NamedRepository {

    @Override
    default String name(){
        return "Lịch sử kỳ học";
    }

    @Override
    default String entity(){
        return "Term Enrollment Event";
    };
}
