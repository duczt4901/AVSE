package com.staff_service.domain.entity;

import com.staff_service.domain.entity.embedded.StaffPermissionGlobalEmbeddedId;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "staff_permission_global", schema = "staff")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StaffPermissionGlobal {

    @EmbeddedId
    private StaffPermissionGlobalEmbeddedId id;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("staffId")
    @JoinColumn(name = "staff_id")
    private Staff staff;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("roleId")
    @JoinColumn(name = "role_id")
    private Role role;


}
