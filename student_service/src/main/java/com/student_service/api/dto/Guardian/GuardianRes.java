package com.student_service.api.dto.Guardian;

import java.util.UUID;

public record GuardianRes (
    UUID id,
    String fullName,
    Integer phone,
    Boolean gender,
    String type,
    String note
){}
