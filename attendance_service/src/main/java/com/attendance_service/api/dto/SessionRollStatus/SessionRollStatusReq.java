package com.attendance_service.api.dto.SessionRollStatus;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@Builder
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class SessionRollStatusReq {
    @NotBlank(message = "{SessionRollStatus.id.notBlank}")
    @Size(max = 32, message = "{SessionRollStatus.id.size}")
    private String id;

    @NotBlank(message = "{SessionRollStatus.displayName.notBlank}")
    @Size(max = 64, message = "{SessionRollStatus.displayName.size}")
    private String displayName;
}