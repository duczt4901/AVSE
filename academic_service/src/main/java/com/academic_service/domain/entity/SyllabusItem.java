package com.academic_service.domain.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;


@Entity
@Table(
    name = "syllabus_item", schema = "academic",
    uniqueConstraints = @UniqueConstraint
    (
        name = "uq_syllabus_item_order",
        columnNames = {"ordinal", "syllabus_id"}
    )
)
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SyllabusItem {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", nullable = false)
    private UUID id;

    @Column(name = "display_name", nullable = false, length = 64)
    private String displayName;

    @Column(name = "ordinal", nullable = false)
    private Integer ordinal;

    @Column(name = "objectives")
    private String objectives;

    @Column(name = "description", length = 500)
    private String description;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "syllabus_id", nullable = false)
    private Syllabus syllabus;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "resource_ref_id", nullable = false)
    private ResourceRef resource;
}
