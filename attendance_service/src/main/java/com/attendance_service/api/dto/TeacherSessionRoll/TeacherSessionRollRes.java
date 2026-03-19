package com.attendance_service.api.dto.TeacherSessionRoll;

import java.time.LocalDate;
import java.util.UUID;

public record TeacherSessionRollRes(
    UUID id,
    String sessionRollStatusId,
    UUID staffId,
    UUID sessionId,
    LocalDate recordedAt,
    String note
) {}