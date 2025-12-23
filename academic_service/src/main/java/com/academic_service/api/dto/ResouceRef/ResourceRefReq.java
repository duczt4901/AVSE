package com.academic_service.api.dto.ResouceRef;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.Map;

@Builder
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class ResourceRefReq {
    @NotNull(message = "{ResourceRef.id.notBlank}")
    private Integer id;

    @NotBlank(message = "{ResourceRef.displayName.notBlank}")
    private String displayName;

    @NotBlank(message = "{ResourceRef.url.notBlank}")
    private String url;

    private Map<String, Object> metadata;

    @NotBlank(message = "{ResourceRef.resourceType.notBlank}")
    private String resourceType;
}
