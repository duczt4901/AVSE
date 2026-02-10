package com.student_service.domain.repository;

import com.common.jpa.BaseStringIdRepository;
import com.common.jpa.NamedRepository;
import com.student_service.domain.entity.TermEnrollmentStatusType;

public interface TermEnrollmentStatusTypeRepo extends BaseStringIdRepository<TermEnrollmentStatusType>, NamedRepository {

    @Override
    default String name() {
        return "Trạng thái ghi danh";
    }

    @Override
    default String entity(){
        return "Term Enrollment";
    }
}
