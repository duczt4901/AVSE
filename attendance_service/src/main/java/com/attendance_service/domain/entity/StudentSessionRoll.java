package com.attendance_service.domain.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "student_session_roll", schema = "attendance")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StudentSessionRoll {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", nullable = false, updatable = false)
    private UUID id;

    @Column(name = "term_enrollment_id", nullable = false)
    private UUID termEnrollmentId;

    @Column(name = "recorded_at", nullable = false)
    private LocalDate recordedAt;

    @Column(name = "defer_ticket_id")
    private Integer deferTicketId;

    @Column(name = "note")
    private String note;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
        name = "session_id",
        nullable = false,
        foreignKey = @ForeignKey(name = "fk_student_session_roll__session_id")
    )
    private Session session;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
        name = "session_roll_status_id",
        foreignKey = @ForeignKey(name = "fk_student_session_roll__session_roll_status_id")
    )
    private SessionRollStatus sessionRollStatus;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
        name = "makeup_session_id",
        foreignKey = @ForeignKey(name = "fk_student_session_roll__makeup_session_id")
    )
    private Session makeupSession;
}