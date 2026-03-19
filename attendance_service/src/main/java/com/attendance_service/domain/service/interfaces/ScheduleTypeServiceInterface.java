package com.attendance_service.domain.service.interfaces;

import com.attendance_service.api.dto.ScheduleType.ScheduleTypeReq;
import com.attendance_service.api.dto.ScheduleType.ScheduleTypeRes;

import java.util.List;

public interface ScheduleTypeServiceInterface {
    List<ScheduleTypeRes> getAll();

    ScheduleTypeRes getById(String id);

    ScheduleTypeRes create(ScheduleTypeReq req);

    ScheduleTypeRes update(String id, ScheduleTypeReq req);

    String delete(String id);
}
