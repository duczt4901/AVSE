package com.attendance_service.domain.repository;

import com.attendance_service.domain.entity.Session;
import com.common.jpa.BaseRepository;
import com.common.jpa.NamedRepository;
import java.util.UUID;

public interface SessionRepo extends BaseRepository<Session, UUID>, NamedRepository {

    @Override
    default String name() {
        return "Buổi học";
    }

    @Override
    default String entity() {
        return "Session";
    }
}