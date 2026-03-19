package com.attendance_service.domain.repository;

import com.attendance_service.domain.entity.Schedule;
import com.common.jpa.BaseRepository;
import com.common.jpa.NamedRepository;
import java.util.UUID;

public interface ScheduleRepo extends BaseRepository<Schedule, UUID>, NamedRepository {

    @Override
    default String name() {
        return "Lịch chung";
    }

    @Override
    default String entity() {
        return "Schedule";
    }
}