package com.attendance_service.api.dto.Session;

import java.time.LocalDate;
import java.util.UUID;

public record SessionRes(
    UUID id,
    Boolean rollCallLocked,
    LocalDate rollCallLockedAt,
    String note,
    String roomId,
    UUID makeupSessionId,
    UUID classSectionId,
    UUID scheduleId,
    String sessionStatusId
) {}