package com.staff_service.domain.entity;

import com.staff_service.domain.entity.embedded.RoleActivityEmbeddedId;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "role_activity", schema = "staff")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RoleActivity {
    @EmbeddedId
    @Column(unique = true)
    private RoleActivityEmbeddedId id;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("roleId")
    @JoinColumn(name = "role_id")
    private Role role;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("activityId")
    @JoinColumn(name = "activity_id")
    private Activity activity;

    public static RoleActivity of(Role role, Activity activity,
                                  RoleActivityEmbeddedId id) {
        return new RoleActivity(id, role, activity);
    }
}

