package com.attendance_service.api.dto.ClassScheduling;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Builder
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class ClassSchedulingReq {

    @NotNull(message = "{classSchedulingCarousel.id.notNull}")
    @Size(max = 32, message = "{classSchedulingCarousel.id.size}")
    private String id;

    @NotNull(message = "{classSchedulingCarousel.periodId.notNull}")
    private Integer periodId;

    @NotNull(message = "{classSchedulingCarousel.weekdayLuId.notNull}")
    private Integer weekdayLuId;
}
