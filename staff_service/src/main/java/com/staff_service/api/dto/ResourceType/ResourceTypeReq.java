package com.staff_service.api.dto.ResourceType;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Builder
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class ResourceTypeReq {
    @NotBlank(message = "{ResourceType.id.notBlank}")
    @Size(max = 32, message = "{ResourceType.id.size}")
    private String id;

    @NotBlank(message = "{ResourceType.displayName.notBlank}")
    @Size(max = 64, message = "{ResourceType.displayName.size}")
    private String displayName;

    private boolean active;
}
