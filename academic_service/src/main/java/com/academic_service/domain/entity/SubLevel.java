package com.academic_service.domain.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "sub_level", schema = "academic")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SubLevel {
    @Id
    @Column(name = "id",nullable = false, length = 32)
    private String id;

    @Column(name = "display_name",nullable = false, length = 64)
    private String displayName;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "level_id", nullable = false)
    private Level level;
}
