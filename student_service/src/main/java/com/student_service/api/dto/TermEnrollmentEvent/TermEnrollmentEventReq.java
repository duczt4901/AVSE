package com.student_service.api.dto.TermEnrollmentEvent;

import jakarta.validation.constraints.NotNull;

import java.time.OffsetDateTime;
import java.util.UUID;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Builder
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class TermEnrollmentEventReq {
    @NotNull(message = "{TermEnrollmentEvent.eventAtSessionOrdinal.notNull}")
    private OffsetDateTime eventAtSessionOrdinal;

    @NotNull(message = "{TermEnrollmentEvent.staffId.notNull}")
    private UUID staffId;

    @NotNull(message = "{TermEnrollmentEvent.deferTicket.notNull}")
    private Integer deferTicket;

    @NotNull(message = "{TermEnrollmentEvent.termEnrollment.notNull}")
    private UUID termEnrollmentId;

    @NotNull(message = "{TermEnrollmentEvent.fromStatusTypeId.notNull}")
    private String fromStatusTypeId;

    @NotNull(message = "{TermEnrollmentEvent.toStatusTypeId.notNull}")
    private String toStatusTypeId;

    private String note;
}
