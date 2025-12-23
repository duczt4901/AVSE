package com.staff_service.api.dto.Role;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Builder
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class RoleUpdateReq {

    @NotBlank(message = "{Role.displayName.notBlank}")
    @Size(min = 3, max = 64, message = "{Role.displayName.size}")
    private String displayName;

    @NotNull(message = "{Role.active.notNull}")
    private Boolean active;
}

