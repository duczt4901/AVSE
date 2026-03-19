package com.attendance_service.domain.service.interfaces;

import com.attendance_service.api.dto.Event.EventReq;
import com.attendance_service.api.dto.Event.EventRes;

import java.util.List;

public interface EventServiceInterface {
    List<EventRes> getAll();

    EventRes getById(Integer id);

    EventRes create(EventReq req);

    EventRes update(Integer id, EventReq req);

    String delete(Integer id);
}
