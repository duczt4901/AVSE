package com.attendance_service.domain.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "session", schema = "attendance")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Session {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", nullable = false, updatable = false)
    private UUID id;

    @Column(name = "room_id", nullable = false, length = 32)
    private String roomId;

    @Column(name = "roll_call_locked", nullable = false)
    private Boolean rollCallLocked;

    @Column(name = "roll_call_locked_at")
    private LocalDate rollCallLockedAt;

    @Column(name = "note")
    private String note;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
        name = "makeup_session_id",
        foreignKey = @ForeignKey(name = "fk_session__session_id")
    )
    private Session makeupSession;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "class_section_id",
            nullable = false,
            foreignKey = @ForeignKey(name = "fk_session__class_section_id")
    )
    private ClassSection classSection;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
        name = "schedule_id",
        foreignKey = @ForeignKey(name = "fk_session__schedule_id")
    )
    private Schedule schedule;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "session_status_id", nullable = false)
    private SessionStatus sessionStatus;
}