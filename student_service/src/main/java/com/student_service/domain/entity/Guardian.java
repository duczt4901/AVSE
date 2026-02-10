package com.student_service.domain.entity;

import com.student_service.domain.entity.enums.GuardianType;
import jakarta.persistence.*;
import lombok.*;

import java.util.Set;
import java.util.UUID;

@Entity
@Table(name = "guardian", schema = "student")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Guardian {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", nullable = false, updatable = false)
    private UUID id;

    @Column(name = "full_name", nullable = false)
    private String fullName;

    @Column(name = "phone")
    private Integer phone;

    @Column(name = "gender")
    private Boolean gender;

    @Column(name = "type", length = 32)
    @Enumerated(EnumType.STRING)
    private GuardianType type;

    @Column(name = "note")
    private String note;

    @OneToMany(mappedBy = "guardian", fetch = FetchType.LAZY)
    private Set<StudentProfile> studentProfiles;
}
