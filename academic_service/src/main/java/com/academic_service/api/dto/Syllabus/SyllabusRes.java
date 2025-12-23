package com.academic_service.api.dto.Syllabus;

import java.util.UUID;

public record SyllabusRes(
        UUID courseId,
        String title,
        String description,
        String status
) { }
