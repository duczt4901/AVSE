package com.student_service.domain.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "cambridge", schema = "student")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Cambridge {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false, updatable = false)
    private Long id;

    @Column(name = "registered_date")
    private LocalDate registeredDate;

    @Column(name = "exam_date")
    private LocalDate examDate;

    @Column(name = "shield")
    private Long shield;

    @Column(name = "note")
    private String note;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "student_profile_id", foreignKey = @ForeignKey(name = "fk_cambridge__student_profile_id"))
    private StudentProfile studentProfile;
}
