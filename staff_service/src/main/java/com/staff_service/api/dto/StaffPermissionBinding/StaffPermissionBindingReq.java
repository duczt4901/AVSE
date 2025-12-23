package com.staff_service.api.dto.StaffPermissionBinding;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StaffPermissionBindingReq {

    @NotNull(message = "{Staff.id.notNull}")
    private UUID staffId;

    @NotBlank(message = "{Role.id.notBlank}")
    @Size(max = 32, message = "{Role.id.size}")
    private String roleId;

    @NotBlank(message = "{ResourceType.id.notBlank}")
    @Size(max = 32, message = "{ResourceType.id.size}")
    private String resourceTypeId;

    @NotNull(message = "{StaffPermissionBinding.resourceIndexing.notBlank}")
    private Long resourceIndexing;

    private Boolean active;
    private Instant validFrom;
    private Instant validTo;
}
