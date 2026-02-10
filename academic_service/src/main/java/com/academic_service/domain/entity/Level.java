package com.academic_service.domain.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;


@Entity
@Table(name = "level", schema = "academic")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Level {
    @Id
    @Column(name = "id", nullable = false, unique = true, length = 32)
    private String id;

    @Column(name = "display_name", nullable = false, length = 64)
    private String displayName;

    @OneToMany(mappedBy = "level", fetch = FetchType.LAZY)
    private List<SubLevel> subLevels;
}
