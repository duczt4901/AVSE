package com.academic_service.api.dto.Course;

import java.util.UUID;

public record CourseRes (
    UUID id,
    String displayName,
    Integer price,
    Integer targetSessionCount,
    String learningType,
    String subLevelId
){}
