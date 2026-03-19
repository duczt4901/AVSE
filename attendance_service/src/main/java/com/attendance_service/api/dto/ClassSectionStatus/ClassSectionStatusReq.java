package com.attendance_service.api.dto.ClassSectionStatus;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@Builder
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class ClassSectionStatusReq {
    @NotBlank(message = "{ClassSectionStatus.id.notBlank}")
    @Size(max = 32, message = "{ClassSectionStatus.id.size}")
    private String id;

    @NotBlank(message = "{ClassSectionStatus.displayName.notBlank}")
    @Size(max = 64, message = "{ClassSectionStatus.displayName.size}")
    private String displayName;
}