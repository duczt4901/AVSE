package com.academic_service.api.dto.Term;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Builder
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class TermUpdateReq {
    @NotBlank(message = "{Term.displayName.notBlank}")
    @Size(max = 64, message = "{Term.displayName.size}")
    private String displayName;

    @NotNull(message = "{Term.expectedSessions.noyNull}")
    private Integer expectedSessions;

    @NotBlank(message = "{Season.id.notBlank}")
    @Size(max = 32, message = "{Season.id.size}")
    private String seasonId;

    @NotNull(message = "{Term.yearId.notBlank}")
    private Integer yearId;
}