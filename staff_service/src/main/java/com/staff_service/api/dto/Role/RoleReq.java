package com.staff_service.api.dto.Role;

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
public class RoleReq {

    @NotBlank(message = "{Role.id.notBlank}")
    @Size(min = 3, max = 32, message = "{Role.id.size}")
    private String id;

    @NotBlank(message = "{Role.displayName.notBlank}")
    @Size(min = 3, max = 64, message = "{Role.displayName.size}")
    private String displayName;

    private Boolean system;

    private Boolean active;
}
