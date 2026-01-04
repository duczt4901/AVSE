package com.academic_service.domain.entity;

import com.academic_service.domain.entity.enums.RoomStatus;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "room", schema = "academic")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Room {
    @Id
    @Column(name = "id", nullable = false, unique = true, length = 32)
    private String id;

    @Column(name = "display_name", nullable = false, length = 64)
    private String displayName;

    @Column(name = "description")
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    private RoomStatus status;

    @Column(name = "capacity")
    private Integer capacity;

    @Column(name = "location")
    private String location;
}
