package com.student_service.api.dto.TermEnrollment;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.UUID;

@Builder
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class TermEnrollmentUpdateReq {

    private UUID studentProfileId;

    private UUID termId;

    private UUID classId;

    private UUID subscriptionId;

    private String statusTypeId;

    private OffsetDateTime createdAt;

    private OffsetDateTime activatedAt;

    private LocalDate completedAt;

    private String note;

}
