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
public class TermEnrollmentStatusTypeUpdateReq {
    @NotBlank(message = "{TermEnrollmentStatusType.displayName.notBlank}")
    @Size(max = 64, message = "{TermEnrollmentStatusType.displayName.size}")
    private String displayName;
}
