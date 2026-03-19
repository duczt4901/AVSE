package com.attendance_service.api.dto.ClassSchedulingCarousel;

import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.util.UUID;

@Builder
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class ClassSchedulingCarouselReq {
    @NotNull(message = "{classSchedulingCarousel.classSectionId.notNull}")
    private UUID classSectionId;

    @NotNull(message = "{classSchedulingCarousel.classSectionId.notNull}")
    private Integer classSchedulingId;

    @NotNull(message = "{classSchedulingCarousel.ordinalInWeek.notNull}")
    private Integer ordinalInWeek;
}