package com.academic_service.api.dto.Season;

import java.time.LocalDate;

public record SeasonRes(
    Integer id,
    String displayName,
    LocalDate startDate,
    LocalDate endDate
) {}
