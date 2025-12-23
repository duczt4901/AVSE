package com.academic_service.api.dto.Period;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalTime;

@Builder
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class PeriodReq {

    @NotBlank(message = "{Period.id.notBlank}")
    @Size(max = 32, message = "{Period.id.size}")
    private String id;

    @NotBlank(message = "{Period.displayName.notBlank}")
    @Size(max = 64, message = "{Period.displayName.size}")
    private String displayName;

    @NotNull(message = "{Period.startTime.notNull}")
    private LocalTime startTime;

    @NotNull(message = "{Period.endTime.notNull}")
    private LocalTime endTime;
}
