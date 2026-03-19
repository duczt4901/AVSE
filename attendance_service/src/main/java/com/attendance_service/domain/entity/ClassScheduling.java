package com.attendance_service.domain.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "class_scheduling", schema = "attendance")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ClassScheduling {
    @Id
    @Column(name = "id", nullable = false)
    private String id;

    @Column(name = "period_id", nullable = false)
    private Integer periodId;

    @Column(name = "weekday_lu_id", nullable = false)
    private Integer weekdayLuId;
}