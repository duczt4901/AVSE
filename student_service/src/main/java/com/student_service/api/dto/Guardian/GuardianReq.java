package com.student_service.api.dto.Guardian;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Builder
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class GuardianReq {

    @NotBlank(message = "{Guardian.fullName.notNull}")
    private String fullName;

    @NotNull(message = "{Guardian.phone.notNull}")
    private Integer phone;

    private Boolean gender;

    private String type;

    private String note;
}
