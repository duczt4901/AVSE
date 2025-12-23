package com.staff_service.domain.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(
    name = "staff_permission_binding",
    schema = "staff",
    uniqueConstraints = {
        @UniqueConstraint( name = "uq_spb__staff_id__role_id__resource_type_id",
            columnNames = {
                "staff_id",
                "role_id",
                "resource_type_id",
                "resource_indexing"
            }
        )
    }
)
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StaffPermissionBinding {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "staff_id", nullable = false)
    private Staff staff;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "role_id", nullable = false)
    private Role role;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "resource_type_id", nullable = false)
    private ResourceType resourceType;

    @Column(name = "resource_indexing", nullable = false)
    private Long resourceIndexing;

    @Column(name = "is_active", nullable = false)
    private Boolean active;
    private Instant validFrom;
    private Instant validTo;
}
