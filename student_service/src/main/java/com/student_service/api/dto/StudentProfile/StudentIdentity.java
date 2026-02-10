package com.student_service.api.dto.StudentProfile;

import java.util.UUID;

public record StudentIdentity(
    UUID id,
    String fullName,
    String englishName
) {}
