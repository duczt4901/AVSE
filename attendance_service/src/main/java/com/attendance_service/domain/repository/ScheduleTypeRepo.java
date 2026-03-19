package com.attendance_service.domain.repository;

import com.attendance_service.domain.entity.ScheduleType;
import com.common.jpa.BaseStringIdRepository;
import com.common.jpa.NamedRepository;

public interface ScheduleTypeRepo extends BaseStringIdRepository<ScheduleType>, NamedRepository {

    @Override
    default String name() {
        return "Loại lịch chung";
    }

    @Override
    default String entity() {
        return "Schedule Type";
    }
}