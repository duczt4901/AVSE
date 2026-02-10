package com.student_service.api.dto.TicketType;

public record TicketTypeRes (
    String id,
    String displayName,
    Integer maxAbsentCount,
    String description
) {}
