package com.attendance_service.domain.repository;

import com.attendance_service.domain.entity.TeacherSessionRoll;
import com.common.jpa.BaseRepository;
import com.common.jpa.NamedRepository;
import java.util.UUID;

public interface TeacherSessionRollRepo extends BaseRepository<TeacherSessionRoll, UUID>, NamedRepository {

    @Override
    default String name() {
        return "Điểm danh giáo viên";
    }

    @Override
    default String entity() {
        return "Teacher Session Roll";
    }
}