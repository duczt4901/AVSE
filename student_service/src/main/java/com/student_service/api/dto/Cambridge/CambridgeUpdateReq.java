package com.student_service.api.dto.Cambridge;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.UUID;

@Builder
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class CambridgeUpdateReq {

    private LocalDate registeredDate;

    private LocalDate examDate;

    @NotNull(message = "{Cambridge.shield.notNull}")
    private Long shield;

    @NotNull(message = "{Cambridge.studentProfileId.notNull}")
    private UUID studentProfileId;

    private String note;
}
