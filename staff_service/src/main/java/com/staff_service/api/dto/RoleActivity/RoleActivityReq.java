package com.staff_service.api.dto.RoleActivity;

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
public class RoleActivityReq {

    @NotBlank(message = "{RoleActivity.roleId.notBlank}")
    @Size(max = 64, message = "{RoleActivity.roleId.size}")
    private String roleId;

    @NotBlank(message = "{RoleActivity.activityId.notBlank}")
    @Size(max = 64, message = "{RoleActivity.activityId.size}")
    private String activityId;
}
