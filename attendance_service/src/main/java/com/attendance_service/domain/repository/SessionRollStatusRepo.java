package com.attendance_service.domain.repository;

import com.attendance_service.domain.entity.SessionRollStatus;
import com.common.jpa.BaseStringIdRepository;
import com.common.jpa.NamedRepository;

public interface SessionRollStatusRepo extends BaseStringIdRepository<SessionRollStatus>, NamedRepository {

    @Override
    default String name() {
        return "Trạng thái điểm danh";
    }

    @Override
    default String entity() {
        return "Session Roll Status";
    }
}