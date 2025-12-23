package com.staff_service.api.dto.ResourceType;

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
public class ResourceTypeUpdateReq {

    @NotBlank(message = "{ResourceType.displayName.notBlank}")
    @Size(max = 64, message = "{ResourceType.displayName.size}")
    private String displayName;

    private Boolean active;
}

