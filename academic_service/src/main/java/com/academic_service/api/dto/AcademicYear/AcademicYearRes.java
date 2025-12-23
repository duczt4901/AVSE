package com.academic_service.api.dto.AcademicYear;

import java.time.LocalDate;

public record AcademicYearRes(
    Integer id,
    LocalDate startDate,
    LocalDate endDate
){}