package com.attendance_service.domain.service.interfaces;

import com.attendance_service.api.dto.Schedule.ScheduleReq;
import com.attendance_service.api.dto.Schedule.ScheduleRes;

import java.util.List;
import java.util.UUID;

public interface ScheduleServiceInterface {

    List<ScheduleRes> getAll();

    ScheduleRes getById(UUID id);

    ScheduleRes create(ScheduleReq req);

    ScheduleRes update(UUID id, ScheduleReq req);

    String delete(UUID id);
}
