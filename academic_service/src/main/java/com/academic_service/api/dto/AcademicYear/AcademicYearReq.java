package com.academic_service.api.dto.AcademicYear;

import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDate;


@Builder
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class AcademicYearReq {
    @NotNull(message = "{AcademicYear.id.notBlank}")
    private Integer id;

    @NotNull(message = "{AcademicYear.startDate.notNull}")
    private LocalDate startDate;

    @NotNull(message = "{AcademicYear.endDate.notNull}")
    private LocalDate endDate;
}