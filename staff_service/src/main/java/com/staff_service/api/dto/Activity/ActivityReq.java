package com.staff_service.api.dto.Activity;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Builder
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class ActivityReq {
    @NotBlank(message = "{activity.id.notBlank}")
    @Size(max = 32, message = "{activity.id.size}")
    private String id;

    @NotBlank(message = "{activity.displayName.notBlank}")
    @Size(max = 64, message = "{activity.displayName.size}")
    private String displayName;

    private Boolean active;
}