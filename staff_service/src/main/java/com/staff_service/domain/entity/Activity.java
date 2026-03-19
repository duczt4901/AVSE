package com.staff_service.domain.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.Set;

@Entity
@Table(name = "activity", schema = "staff")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Activity {

    @Id
    @Column(name = "id", length = 32, nullable = false)
    private String id;

    @Column(name = "display_name", length = 64, nullable = false)
    private String displayName;

    @Column(name = "is_active", nullable = false)
    private boolean active;

    @OneToMany(mappedBy = "activity", fetch = FetchType.LAZY)
    private Set<RoleActivity> roleActivities;
}
