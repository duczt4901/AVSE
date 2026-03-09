package com.academic_service.domain.entity;

import com.academic_service.domain.entity.enums.LearningTypeCourse;
import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Entity
@Table(name = "course", schema = "academic")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Course {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", nullable = false, updatable = false)
    private UUID id;

    @Column(name = "display_name", nullable = false, length = 255)
    private String displayName;

    @Column(name = "price", nullable = false)
    private Integer price;

    @Column(name = "target_session_count", nullable = false)
    private Integer targetSessionCount;

    @Enumerated(EnumType.STRING)
    @Column(name = "learning_type", nullable = false)
    private LearningTypeCourse learningType;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sub_level_id", nullable = false)
    private SubLevel subLevel;
}
