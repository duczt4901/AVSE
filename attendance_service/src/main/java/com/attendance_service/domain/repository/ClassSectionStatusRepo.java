package com.attendance_service.domain.repository;

import com.attendance_service.domain.entity.ClassSectionStatus;
import com.common.jpa.BaseStringIdRepository;
import com.common.jpa.NamedRepository;

public interface ClassSectionStatusRepo extends BaseStringIdRepository<ClassSectionStatus>, NamedRepository {

    @Override
    default String name() {
        return "Trạng thái lớp học phần";
    }

    @Override
    default String entity() {
        return "Class Section Status";
    }
}