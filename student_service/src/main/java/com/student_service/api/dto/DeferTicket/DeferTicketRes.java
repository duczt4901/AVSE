package com.student_service.api.dto.DeferTicket;

import java.time.OffsetDateTime;
import java.util.UUID;

public record DeferTicketRes(
    Integer id,
    OffsetDateTime requestDate,
    OffsetDateTime expectedReturnDate,
    OffsetDateTime actualReturnDate,
    OffsetDateTime finalizeAt,
    UUID handleBy,
    UUID approvedBy,
    UUID termEnrollmentId,
    String finalDecision,
    String note,
    String ticketTypeId
) {}
