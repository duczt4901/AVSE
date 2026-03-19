package com.attendance_service.domain.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "schedule", schema = "attendance")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Schedule {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", nullable = false, updatable = false)
    private UUID id;

    @Column(name = "note")
    private String note;

    @Column(name = "at_period", nullable = false)
    private Integer atPeriod;

    @Column(name = "at_term", nullable = false)
    private Integer atTerm;

    @Column(name = "at_date", nullable = false)
    private LocalDate atDate;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "schedule_type_id",
            nullable = false,
            foreignKey = @ForeignKey(name = "fk_schedule__schedule_type_id")
    )
    private ScheduleType scheduleType;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "event_id",
            foreignKey = @ForeignKey(name = "fk_schedule__event_id")
    )
    private Event event;

    @OneToMany(mappedBy = "schedule", fetch = FetchType.LAZY)
    private List<Session> sessions;
}