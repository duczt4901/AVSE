package com.student_service.domain.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@Table(name = "term_enrollment_event", schema = "student")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TermEnrollmentEvent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false, updatable = false)
    private UUID id;

    @Column(name = "event_at_session_ordinal")
    private OffsetDateTime eventAtSessionOrdinal;

    @Column(name = "staff_id")
    private UUID staffId;

    @Column(name = "note")
    private String note;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "defer_ticket_id",                       foreignKey = @ForeignKey(name = "fk_tee__defer_ticket_id"))
    private DeferTicket deferTicket;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "term_enrollment_id",                    foreignKey = @ForeignKey(name = "fk_tee__term_enrollment_id"))
    private TermEnrollment termEnrollment;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "from_term_enrollment_status_type_id",   foreignKey = @ForeignKey(name = "fk_tee__from_status_type_id"))
    private TermEnrollmentStatusType fromStatusType;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "to_term_enrollment_status_type_id",     foreignKey = @ForeignKey(name = "fk_tee__to_status_type_id"), nullable = false)
    private TermEnrollmentStatusType toStatusType;
}
