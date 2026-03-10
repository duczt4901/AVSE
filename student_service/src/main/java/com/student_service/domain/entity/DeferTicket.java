package com.student_service.domain.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@Table(
        name = "defer_ticket",
        schema = "student",
        uniqueConstraints = {
                @UniqueConstraint(name = "uq_defer_ticket__term_enrollment_id", columnNames = "term_enrollment_id")
        }
)
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DeferTicket {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false, updatable = false)
    private Integer id;

    @Column(name = "request_date")
    private OffsetDateTime requestDate;

    @Column(name = "expected_return_date")
    private OffsetDateTime expectedReturnDate;

    @Column(name = "actual_return_date")
    private OffsetDateTime actualReturnDate;

    @Column(name = "handle_by")
    private UUID handleBy;

    @Column(name = "finalize_at")
    private OffsetDateTime finalizeAt;

    @Column(name = "final_decision", length = 32)
    private String finalDecision;

    @Column(name = "approved_by")
    private UUID approvedBy;

    @Column(name = "note")
    private String note;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "term_enrollment_id",    foreignKey = @ForeignKey(name = "fk_defer_ticket__term_enrollment_id"))
    private TermEnrollment termEnrollment;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ticket_type_id",        foreignKey = @ForeignKey(name = "fk_defer_ticket__ticket_type_id"))
    private TicketType ticketType;
}
