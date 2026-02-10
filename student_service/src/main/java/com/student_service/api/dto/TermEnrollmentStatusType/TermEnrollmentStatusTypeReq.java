package com.student_service.api.dto.TermEnrollmentStatusType;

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
public class TermEnrollmentStatusTypeReq {

    @NotBlank(message = "{TermEnrollmentStatusType.id.notBlank}")
    @Size(max = 32, message = "{TermEnrollmentStatusType.id.size}")
    private String id;

    @NotBlank(message = "{TermEnrollmentStatusType.displayName.notBlank}")
    @Size(max = 64, message = "{TermEnrollmentStatusType.displayName.size}")
    private String displayName;
}
