package com.staff_service.api.dto.StaffPermissionGlobal;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Builder
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class StaffPermissionGlobalReq {
    @NotBlank(message = "{Role.id.notBlank}")
    @Size(max = 32, message = "{Role.id.size}")
    private String roleId;

    @NotNull(message = "{Staff.id.notNull}")
    private UUID staffId;
}
