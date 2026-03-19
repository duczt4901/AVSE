package com.attendance_service.api.dto.StudentSessionRoll;

import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDate;
import java.util.UUID;

@Builder
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class StudentSessionRollReq {
    @NotNull(message = "{sessionRollStatus.id.notNull}")
    private String sessionRollStatusId;

    @NotNull(message = "{termEnrollment.id.notNull}")
    private UUID termEnrollmentId;

    @NotNull(message = "{session.id.notNull}")
    private UUID sessionId;

    private UUID makeupSessionId;

    @NotNull(message = "{studentSessionRoll.recordedAt.notNull}")
    private LocalDate recordedAt;

    private Integer deferTicketId;

    private String note;
}