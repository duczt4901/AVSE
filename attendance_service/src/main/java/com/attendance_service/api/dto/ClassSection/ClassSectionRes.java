package com.attendance_service.api.dto.ClassSection;

import java.util.UUID;

public record ClassSectionRes(
    UUID id,
    UUID courseId,
    Integer subLevelId,
    UUID termId,
    String roomId,
    String classSectionStatusId,
    String code,
    String name,
    String note
) {}