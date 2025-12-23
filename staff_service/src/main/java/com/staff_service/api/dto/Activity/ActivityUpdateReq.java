package com.staff_service.api.dto.Activity;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ActivityUpdateReq {

    @NotBlank(message = "{Activity.displayName.notBlank}")
    @Size(max = 64, message = "{Activity.displayName.size}")
    private String displayName;

    private Boolean active;
}

