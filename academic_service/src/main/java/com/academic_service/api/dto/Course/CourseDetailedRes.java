package com.academic_service.api.dto.Course;

import com.academic_service.api.dto.SubLevel.SubLevelRes;

import java.util.UUID;

public record CourseDetailedRes (
    UUID id,
    String displayName,
    Integer price,
    Integer targetSessionCount,
    String learningType,
    SubLevelRes subLevel
){}
