package com.attendance_service.api.dto.Session;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDate;
import java.util.UUID;

@Builder
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class SessionReq {
    private UUID makeupSessionId;

    @NotNull(message = "{session.classSectionId.notNull}")
    private UUID classSectionId;

    @NotBlank(message = "{session.roomId.notBlank}")
    private String roomId;

    @NotBlank(message = "{session.sessionStatusId.notBlank}")
    private String sessionStatusId;

    @NotNull(message = "{session.rollCallLocked.notNull}")
    private Boolean rollCallLocked;

    @NotNull(message = "{session.scheduleId.notNull}")
    private UUID scheduleId;

    private LocalDate rollCallLockedAt;

    private String note;
}