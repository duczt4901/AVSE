package com.attendance_service.domain.repository;

import com.attendance_service.domain.entity.StudentSessionRoll;
import com.common.jpa.BaseRepository;
import com.common.jpa.NamedRepository;
import java.util.UUID;

public interface StudentSessionRollRepo extends BaseRepository<StudentSessionRoll, UUID>, NamedRepository {

    @Override
    default String name() {
        return "Điểm danh học viên";
    }

    @Override
    default String entity() {
        return "Student Session Roll";
    }
}