package com.attendance_service.api.dto.SessionStatus;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@Builder
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class SessionStatusReq {
    @NotBlank( message = "{sessionStatus.id.notBlank}")
    @Size(max = 32, message = "{sessionStatus.id.size}")
    private String id;

    @NotBlank( message = "{sessionStatus.displayName.notBlank}")
    @Size(max = 64, message = "{sessionStatus.displayName.size}")
    private String displayName;
}