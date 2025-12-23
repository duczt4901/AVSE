package com.academic_service.domain.entity;

import jakarta.persistence.*;
import lombok.*;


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
}
