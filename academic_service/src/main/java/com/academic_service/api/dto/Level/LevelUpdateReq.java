package com.academic_service.api.dto.Level;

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
public class LevelUpdateReq {
    @NotBlank(message = "{Level.displayName.notBlank}")
    @Size(max = 64, message = "{Level.displayName.size}")
    private String displayName;
}
