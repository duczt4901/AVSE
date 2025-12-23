package com.staff_service.domain.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.Set;

@Entity
@Table(
    name = "role",
    schema = "staff",
    uniqueConstraints = {
        @UniqueConstraint(name = "uq_role__display_name", columnNames = "display_name")
    }
)
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Role {

    @Id
    @Column(name = "id", length = 32, nullable = false)
    private String id;

    @Column(name = "display_name", length = 64, nullable = false)
    private String displayName;

    @Column(name = "is_system", nullable = false)
    private Boolean system;

    @Column(name = "is_active", nullable = false)
    private Boolean active;

    @OneToMany(mappedBy = "role")
    private Set<RoleActivity> roleActivities;

    @OneToMany(mappedBy = "role")
    private Set<StaffPermissionBinding> permissionBindings;

    @OneToMany(mappedBy = "role")
    private Set<StaffPermissionGlobal> globalPermissions;
}
