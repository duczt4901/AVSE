package com.attendance_service.domain.repository;

import com.attendance_service.domain.entity.ClassScheduling;
import com.common.jpa.BaseRepository;
import com.common.jpa.BaseStringIdRepository;
import com.common.jpa.NamedRepository;

public interface ClassSchedulingRepo extends BaseStringIdRepository<ClassScheduling>, NamedRepository {

    @Override
    default String name() {
        return "Lịch học chung";
    }

    @Override
    default String entity() {
        return "Class Scheduling";
    }
}
