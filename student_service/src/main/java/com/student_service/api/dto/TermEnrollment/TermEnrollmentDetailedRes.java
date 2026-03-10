package com.student_service.api.dto.TermEnrollment;

import com.student_service.api.dto.StudentProfile.StudentIdentity;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.UUID;

public record TermEnrollmentDetailedRes (
    UUID id,
    String termEnrollmentStatusTypeId,
    StudentIdentity studentIdentity,
    UUID termId,
    UUID classId,
    UUID subscriptionId,
    OffsetDateTime createdAt,
    OffsetDateTime activatedAt,
    LocalDate completedAt,
    String note
){}
