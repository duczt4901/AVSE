package com.student_service.domain.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.Set;
import java.util.UUID;

@Entity
@Table(
        name = "term_enrollment",
        schema = "student",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uq_term_enrollment__student_profile_id__term_id",
                        columnNames = {"student_profile_id", "term_id"}
                )
        }
)
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TermEnrollment {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", nullable = false, updatable = false)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "term_enrollment_status_type_id",
            nullable = false,
            foreignKey = @ForeignKey(name = "fk_term_enrollment__status_type_id")
    )
    private TermEnrollmentStatusType termEnrollmentStatusType;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "student_profile_id",
            foreignKey = @ForeignKey(name = "fk_term_enrollment__student_profile_id")
    )
    private StudentProfile studentProfile;

    // logical references (other service DB)
    @Column(name = "term_id")
    private UUID termId;

    @Column(name = "class_id")
    private UUID classId;

    @Column(name = "subscription_id")
    private UUID subscriptionId;

    @Column(name = "created_at")
    private OffsetDateTime createdAt;

    @Column(name = "activated_at")
    private OffsetDateTime activatedAt;

    @Column(name = "completed_at")
    private LocalDate completedAt;

    @Column(name = "note")
    private String note;

    @OneToMany(mappedBy = "termEnrollment")
    private Set<DeferTicket> deferTickets;

    @OneToMany(mappedBy = "termEnrollment")
    private Set<TermEnrollmentEvent> events;
}
