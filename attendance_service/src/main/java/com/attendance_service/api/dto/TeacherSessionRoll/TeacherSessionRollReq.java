package com.attendance_service.api.dto.TeacherSessionRoll;

import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDate;
import java.util.UUID;

@Builder
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class TeacherSessionRollReq {
    @NotNull(message = "{sessionRollStatus.id.notNull}")
    private String sessionRollStatusId;

    @NotNull(message = "{teacherSessionRoll.staffId.notNull}")
    private UUID staffId;

    @NotNull(message = "{teacherSessionRoll.sessionId.notNull}")
    private UUID sessionId;

    @NotNull(message = "{teacherSessionRoll.recordedAt.notNull}")
    private LocalDate recordedAt;

    private String note;
}