package com.academic_service.api.dto.AcademicYear;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Builder
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class AcademicYearUpdateReq {
    @NotNull(message = "{AcademicYear.startDate.notNull}")
    private LocalDate startDate;

    @NotNull(message = "{AcademicYear.endDate.notNull}")
    private LocalDate endDate;
}
