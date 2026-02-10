package com.student_service.domain.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.OffsetDateTime;
import java.util.Set;
import java.util.UUID;

@Entity
@Table(name = "student_profile", schema = "student")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StudentProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", nullable = false, updatable = false)
    private UUID id;

    @Column(name = "full_name", nullable = false)
    private String fullName;

    @Column(name = "english_name")
    private String englishName;

    @Column(name = "gender")
    private Boolean gender;

    @Column(name = "sublevel_id", length = 32)
    private String sublevelId;

    @Column(name = "joined_date", nullable = false)
    private OffsetDateTime joinedDate;

    @Column(name = "birthday")
    private OffsetDateTime birthday;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "guardian_id",
            foreignKey = @ForeignKey(name = "fk_student_profile__guardian_id")
    )
    private Guardian guardian;

    @Column(name = "note")
    private String note;
}