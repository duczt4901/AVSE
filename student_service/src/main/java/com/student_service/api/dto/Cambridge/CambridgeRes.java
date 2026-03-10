package com.student_service.api.dto.Cambridge;

import java.time.LocalDate;

public record CambridgeRes (
    Integer id,
    LocalDate registeredDate,
    LocalDate examDate,
    Long shield,
    String note,
    String studentProfileId
){}
