package com.attendance_service.api.dto.StudentSessionRoll;

import java.time.LocalDate;
import java.util.UUID;

public record StudentSessionRollRes(
    UUID id,
    String sessionRollStatusId,
    UUID termEnrollmentId,
    UUID sessionId,
    UUID makeupSessionId,
    LocalDate recordedAt,
    Integer deferTicketId,
    String note
) {}