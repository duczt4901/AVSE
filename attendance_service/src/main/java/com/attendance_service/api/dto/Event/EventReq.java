package com.attendance_service.api.dto.Event;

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
public class EventReq {
    @NotNull(message = "{event.startAtDate.notNull}")
    private LocalDate startDate;

    @NotNull(message = "{event.endAtDate.notNull}")
    private LocalDate endDate;

    private Integer startPeriod;
    private Integer endPeriod;

    private Boolean isAnnually;
    private String note;
}
