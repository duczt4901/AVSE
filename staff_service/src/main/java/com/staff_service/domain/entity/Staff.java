package com.staff_service.domain.entity;

import com.staff_service.domain.entity.Enums.StaffStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.Set;
import java.util.UUID;

@Entity
@Table(
    name = "staff",
    schema = "staff",
    uniqueConstraints = {
        @UniqueConstraint( name = "uq_staff__full_name__english_name", columnNames = {"full_name", "english_name"} ),
        @UniqueConstraint( name = "uq_staff__email", columnNames = "email" ),
        @UniqueConstraint( name = "uq_staff__phone", columnNames = "phone" )
    }
)
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Staff {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", nullable = false, updatable = false)
    private UUID id;

    @Column(name = "full_name", length = 64, nullable = false)
    private String fullName;

    @Column(name = "english_name", length = 32)
    private String englishName;

    @Column(name = "email", length = 128, unique = true)
    private String email;

    @Column(name = "birthday")
    private LocalDate birthday;

    @Column(name = "phone", length = 12, nullable = false)
    private String phone;

    @Column(name = "gender")
    private Boolean gender;

    @Column(name = "address", length = 255)
    private String address;

    @Column(name = "note", length = 1024)
    private String note;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private StaffStatus status;

    @OneToMany(mappedBy = "staff")
    private Set<StaffPermissionBinding> permissionBindings;

    @OneToMany(mappedBy = "staff")
    private Set<StaffPermissionGlobal> globalPermissions;
}

