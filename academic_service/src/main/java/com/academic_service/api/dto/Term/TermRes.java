package com.academic_service.api.dto.Term;

import java.util.UUID;

public record TermRes(
        UUID id,
        String displayName,
        Integer expectedSessions,
        String seasonId,
        Integer academicYearId
) {
}
