package com.attendance_service.domain.entity.Embeded;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.*;

import java.io.Serializable;
import java.util.UUID;

@Embeddable
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Builder
@Getter
@Setter
@EqualsAndHashCode
public class ClassSchedulingCarouselEmbeddedId implements Serializable {
    @Column(name = "class_section_id", nullable = false)
    private UUID classSectionId;

    @Column(name = "class_scheduling_id", nullable = false)
    private Integer classSchedulingId;
}
