package com.attendance_service.api.dto.ClassScheduling;


public record ClassSchedulingRes(
    String id,
    Integer periodId,
    Integer weekdayLuId
) {
}
