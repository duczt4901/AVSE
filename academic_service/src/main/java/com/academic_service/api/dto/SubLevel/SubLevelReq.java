package com.academic_service.api.dto.SubLevel;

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
public class SubLevelReq {

    @NotBlank(message = "{SubLevel.id.notBlank}")
    @Size(max = 32, message = "{SubLevel.id.size}")
    private String id;

    @NotBlank(message = "{SubLevel.displayName.notBlank}")
    @Size(max = 64, message = "{SubLevel.displayName.size}")
    private String displayName;

    @NotBlank(message = "{Level.id.notBlank}")
    @Size(max = 32, message = "{Level.id.size}")
    private String levelId;
}
