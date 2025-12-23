package com.staff_service.domain.entity.embedded;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.*;

import java.io.Serializable;
import java.util.UUID;

@Embeddable
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EqualsAndHashCode
public class StaffPermissionGlobalEmbeddedId implements Serializable {

    @Column(name = "staff_id")
    private UUID staffId;

    @Column(name = "role_id", length = 32)
    private String roleId;
}
