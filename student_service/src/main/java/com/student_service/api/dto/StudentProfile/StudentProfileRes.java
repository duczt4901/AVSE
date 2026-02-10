package com.student_service.api.dto.StudentProfile;

import java.time.OffsetDateTime;
import java.util.UUID;

public record StudentProfileRes (
    UUID id,
    String fullName,
    String englishName,
    Boolean gender,
    String sublevelId,
    OffsetDateTime joinedDate,
    OffsetDateTime birthday,
    UUID guardianId,
    String note
) {}
