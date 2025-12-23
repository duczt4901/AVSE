package com.academic_service.api.dto.Period;

import java.time.LocalTime;

public record PeriodRes(
        String id,
        String displayName,
        LocalTime startTime,
        LocalTime endTime
) {
}
