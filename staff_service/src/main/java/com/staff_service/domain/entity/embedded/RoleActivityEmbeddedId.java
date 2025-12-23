package com.staff_service.domain.entity.embedded;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.*;

import java.io.Serializable;

@Embeddable
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Builder
@Getter
@Setter
public class RoleActivityEmbeddedId implements Serializable {
    @Column(name = "role_id", length = 32, nullable = false)
    private String roleId;

    @Column(name = "activity_id", length = 32, nullable = false)
    private String activityId;
}
