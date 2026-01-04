package com.academic_service.api.dto.Season;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Builder
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class SeasonReq {
    @NotBlank(message = "{Season.displayName.notBlank}")
    @Size(max = 64, message = "{Season.displayName.size}")
    private String displayName;

    @NotNull(message = "{Season.startDate.notNull}")
    private LocalDate startDate;

    @NotNull(message = "{Season.endDate.notNull}")
    private LocalDate endDate;
}
