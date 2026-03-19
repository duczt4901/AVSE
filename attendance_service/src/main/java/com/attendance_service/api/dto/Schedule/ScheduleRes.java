package com.attendance_service.api.dto.Schedule;

import java.time.LocalDate;
import java.util.UUID;

public record ScheduleRes(
    UUID id,
    String scheduleTypeId,
    LocalDate atDate,
    Integer atTerm,
    Integer atPeriod,
    Integer eventId,
    String note
) {}