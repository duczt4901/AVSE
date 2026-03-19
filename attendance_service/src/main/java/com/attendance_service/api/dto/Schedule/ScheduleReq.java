package com.attendance_service.api.dto.Schedule;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.time.LocalDate;

@Builder
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class ScheduleReq {
    @NotBlank(message = "{scheduleBlackoutType.id.notBlank}")
    @Size(max = 32, message = "{scheduleBlackoutType.id.size}")
    private String scheduleTypeId;

    @NotNull(message = "{scheduleBlackout.atDate.notNull}")
    private LocalDate atDate;

    @NotNull(message = "{scheduleBlackout.atTerm.notNull}")
    private Integer atTerm;

    @NotNull(message = "{scheduleBlackout.atPeriod.notNull}")
    private Integer atPeriod;

    private Integer eventId;

    private String note;
}