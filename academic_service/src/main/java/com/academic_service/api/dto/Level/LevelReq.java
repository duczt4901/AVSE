package com.academic_service.api.dto.Level;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Builder
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class LevelReq {
    @NotBlank(message = "{Level.id.notBlank}")
    @Size(max = 32, message = "{Level.id.size}")
    private String id;

    @NotBlank(message = "{Level.displayName.notBlank}")
    @Size(max = 64, message = "{Level.displayName.size}")
    private String displayName;
}
