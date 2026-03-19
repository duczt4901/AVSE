package com.attendance_service.api.dto.ScheduleType;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@Builder
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class ScheduleTypeReq {
    @NotBlank(message = "{ScheduleBlackoutTypeReq.id.notBlank}")
    @Size(max = 32, message = "{ScheduleBlackoutTypeReq.id.size}")
    private String id;

    @NotBlank(message = "{ScheduleBlackoutTypeReq.displayName.notBlank}")
    @Size(max = 64, message = "{ScheduleBlackoutTypeReq.displayName.size}")
    private String displayName;
}