package com.student_service.api.dto.Cambridge;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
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
public class CambridgeReq {

    private LocalDate registeredDate;

    private LocalDate examDate;

    @NotNull(message = "{Cambridge.shield.notNull}")
    @Size(message = "{Cambridge.shield.size}")
    private Long shield;

    private String note;

    @NotNull(message = "{Cambridge.studentProfileId.notNull}")
    private UUID studentProfileId;
}
