package com.student_service.api.dto.TermEnrollment;

import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.UUID;

public class TermEnrollmentReq {
    private String statusTypeId;

    @NotNull(message = "{TermEnrollment.studentProfileId.notNull}")
    private UUID studentProfileId;

    @NotNull(message = "{TermEnrollment.termId.notNull}")
    private UUID termId;

    @NotNull(message = "{TermEnrollment.classId.notNull}")
    private UUID classId;

    @NotNull(message = "{TermEnrollment.subscriptionId.notNull}")
    private UUID subscriptionId;

    private OffsetDateTime createdAt;

    private OffsetDateTime activatedAt;

    private LocalDate completedAt;

    private String note;
}
