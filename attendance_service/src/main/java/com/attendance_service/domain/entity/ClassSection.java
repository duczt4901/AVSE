package com.attendance_service.domain.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Entity
@Table(name = "class_section", schema = "attendance")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ClassSection {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", nullable = false, updatable = false)
    private UUID id;

    @Column(name = "course_id", nullable = false)
    private UUID courseId;

    @Column(name = "term_id", nullable = false)
    private UUID termId;

    @Column(name = "sub_level_id", nullable = false)
    private Integer subLevelId;

    @Column(name = "room_id", nullable = false, length = 32)
    private String roomId;

    @Column(name = "code", nullable = false, length = 32)
    private String code;

    @Column(name = "name", nullable = false, length = 64)
    private String name;

    @Column(name = "note")
    private String note;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
        name = "class_section_status_id",
        nullable = false,
        foreignKey = @ForeignKey(name = "fk_class_section__class_section_status_id")
    )
    private ClassSectionStatus classSectionStatus;
}