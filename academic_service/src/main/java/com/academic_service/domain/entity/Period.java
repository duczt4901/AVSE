package com.academic_service.domain.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalTime;

@Entity
@Table(name = "period", schema = "academic")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Period {
    @Id
    @Column(name = "id", nullable = false, length = 32)
    private String id;

    @Column(name = "display_name", nullable = false, length = 64)
    private String displayName;

    @Column(name = "start_time")
    private LocalTime startTime;

    @Column(name = "end_time")
    private LocalTime endTime;
}
