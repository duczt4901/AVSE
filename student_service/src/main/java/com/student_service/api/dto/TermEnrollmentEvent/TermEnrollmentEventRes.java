package com.student_service.api.dto.TermEnrollmentEvent;

import com.student_service.domain.entity.DeferTicket;
import com.student_service.domain.entity.TermEnrollment;
import com.student_service.domain.entity.TermEnrollmentStatusType;

import java.time.OffsetDateTime;
import java.util.UUID;

public record TermEnrollmentEventRes(
    UUID id,
    OffsetDateTime eventAtSessionOrdinal,
    UUID staffId,
    String note,
    Integer deferTicket,
    UUID termEnrollmentId,
    String fromStatusTypeId,
    String toStatusTypeId
) { }
