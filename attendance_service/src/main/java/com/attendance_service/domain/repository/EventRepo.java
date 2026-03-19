package com.attendance_service.domain.repository;

import com.attendance_service.domain.entity.Event;
import com.common.jpa.BaseRepository;
import com.common.jpa.NamedRepository;

public interface EventRepo extends BaseRepository<Event, Integer>, NamedRepository {

    @Override
    default String name() {
        return "Sự kiện";
    }

    @Override
    default String entity() {
        return "Event";
    }

}