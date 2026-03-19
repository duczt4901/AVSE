package com.attendance_service.api.dto.ClassSchedulingCarousel;

import java.util.UUID;

public record ClassSchedulingCarouselRes(
    UUID classSectionId,
    Integer classSchedulingId,
    Integer ordinalInWeek
) {}