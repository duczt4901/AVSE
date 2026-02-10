package com.student_service.domain.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.Set;

@Entity
@Table(
        name = "ticket_type",
        schema = "student",
        uniqueConstraints = {
                @UniqueConstraint(name = "uq_ticket_type__display_name", columnNames = "display_name")
        }
)
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TicketType {

    @Id
    @Column(name = "id", length = 32, nullable = false, updatable = false)
    private String id;

    @Column(name = "display_name", length = 64, nullable = false)
    private String displayName;

    @Column(name = "max_absent_count", nullable = false)
    private Integer maxAbsentCount;

    @Column(name = "description")
    private String description;

    @OneToMany(mappedBy = "ticketType", fetch = FetchType.LAZY)
    private Set<DeferTicket> deferTickets;
}
