package com.student_service.api.dto.TermEnrollment;

import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.UUID;

public record TermEnrollmentRes(
    UUID id,
    String termEnrollmentStatusTypeId,
    UUID studentProfileId,
    UUID termId,
    UUID classId,
    String note
) {}
