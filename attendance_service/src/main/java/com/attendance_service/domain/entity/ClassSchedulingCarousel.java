package com.attendance_service.domain.entity;

import com.attendance_service.domain.entity.Embeded.ClassSchedulingCarouselEmbeddedId;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "class_scheduling_carousel", schema = "attendance")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ClassSchedulingCarousel {

    @EmbeddedId
    private ClassSchedulingCarouselEmbeddedId id;

    @Column(name = "ordinal_in_week")
    private Integer ordinalInWeek;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("classSectionId")
    @JoinColumn(name = "class_section_id")
    private ClassSection classSection;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("classSchedulingId")
    @JoinColumn(name = "class_scheduling_id")
    private ClassScheduling classScheduling;
}
