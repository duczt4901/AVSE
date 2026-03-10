package com.student_service.domain.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.Set;

@Entity
@Table(name = "term_enrollment_status_type", schema = "student")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TermEnrollmentStatusType {

    @Id
    @Column(name = "id", length = 32, nullable = false, updatable = false)
    private String id;

    @Column(name = "display_name", length = 64, nullable = false)
    private String displayName;

    @OneToMany(mappedBy = "termEnrollmentStatusType", fetch = FetchType.LAZY)
    private Set<TermEnrollment> termEnrollments;

    @OneToMany(mappedBy = "fromStatusType", fetch = FetchType.LAZY)
    private Set<TermEnrollmentEvent> fromEvents;

    @OneToMany(mappedBy = "toStatusType", fetch = FetchType.LAZY)
    private Set<TermEnrollmentEvent> toEvents;
}
