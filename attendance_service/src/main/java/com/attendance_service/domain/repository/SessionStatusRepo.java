package com.attendance_service.domain.repository;

import com.attendance_service.domain.entity.SessionStatus;
import com.common.jpa.BaseStringIdRepository;
import com.common.jpa.NamedRepository;

public interface SessionStatusRepo extends BaseStringIdRepository<SessionStatus>, NamedRepository {

    @Override
    default String name() {
        return "Trạng thái buổi học";
    }

    @Override
    default String entity() {
        return "SessionStatus";
    }
}
