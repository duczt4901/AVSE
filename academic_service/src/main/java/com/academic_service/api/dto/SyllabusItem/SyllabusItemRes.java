package com.academic_service.api.dto.SyllabusItem;

import java.util.UUID;

public record SyllabusItemRes(
        UUID id,
        String displayName,
        Integer ordinal,
        String objectives,
        String description,
        UUID syllabusId,
        Integer resourceRefId
) {}