package com.student_service.api.dto.DeferTicket;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.OffsetDateTime;
import java.util.UUID;

@Builder
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class DeferTicketUpdateReq {

    @NotNull(message = "{DeferTicket.expectedReturnDate.notNull}")
    private OffsetDateTime expectedReturnDate;

    private OffsetDateTime actualReturnDate;

    private UUID handleBy;

    private OffsetDateTime finalizeAt;

    private String finalDecision;

    private UUID approvedBy;

    private String note;

    @NotNull(message = "{DeferTicket.ticketType.notNull}")
    private String ticketTypeId;

}
