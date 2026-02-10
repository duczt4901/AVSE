package com.student_service.api.dto.TicketType;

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
public class TicketTypeReq {

    @NotBlank(message = "{TicketType.id.notBlank}")
    @Size(max = 32, message = "{TicketType.id.size}")
    private String id;

    @NotBlank(message = "{TicketType.displayName.notBlank}")
    @Size(max = 64, message = "{TicketType.displayName.size}")
    private String displayName;

    @NotNull(message = "{TicketType.maxAbsentCount.notNull}")
    private Integer maxAbsentCount;

    private String description;
}
