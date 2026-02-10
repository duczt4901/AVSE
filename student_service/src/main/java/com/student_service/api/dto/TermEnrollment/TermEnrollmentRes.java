package com.student_service.api.dto.TermEnrollment;

import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.UUID;

public record TermEnrollmentRes(
    UUID id,
    String statusTypeId,
    UUID studentProfileId,
    UUID termId,
    UUID classId,
    UUID subscriptionId,
    OffsetDateTime createdAt,
    OffsetDateTime activatedAt,
    LocalDate completedAt,
    String note
) {}
