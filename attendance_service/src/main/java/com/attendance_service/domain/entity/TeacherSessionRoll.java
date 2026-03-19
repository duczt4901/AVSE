package com.attendance_service.domain.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "teacher_session_roll", schema = "attendance")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TeacherSessionRoll {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", nullable = false, updatable = false)
    private UUID id;

    @Column(name = "staff_id", nullable = false)
    private UUID staffId;

    @Column(name = "recorded_at", nullable = false)
    private LocalDate recordedAt;

    @Column(name = "note")
    private String note;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "session_id",
            nullable = false,
            foreignKey = @ForeignKey(name = "fk_teacher_session_roll__session_id")
    )
    private Session session;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "session_roll_status_id",
            foreignKey = @ForeignKey(name = "fk_teacher_session_roll__session_roll_status_id")
    )
    private SessionRollStatus sessionRollStatus;
}