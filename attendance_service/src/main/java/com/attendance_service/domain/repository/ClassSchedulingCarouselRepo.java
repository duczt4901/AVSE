package com.attendance_service.domain.repository;

import com.attendance_service.domain.entity.ClassSchedulingCarousel;
import com.attendance_service.domain.entity.Embeded.ClassSchedulingCarouselEmbeddedId;
import com.common.jpa.BaseEmbeddedIdRepository;
import com.common.jpa.NamedRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.UUID;

public interface ClassSchedulingCarouselRepo extends
        BaseEmbeddedIdRepository<ClassSchedulingCarousel, ClassSchedulingCarouselEmbeddedId>,
        NamedRepository,
        JpaSpecificationExecutor<ClassSchedulingCarousel> {
    @Override
    default String name() {
        return "Lịch học xoay vòng";
    }

    @Override
    default String entity() {
        return "Class Scheduling Carousel";
    }

    @Query("""
        select e
        from ClassSchedulingCarousel e
        join fetch e.classSection
        join fetch e.classScheduling
        where e.classSection.id = :classSectionId
    """)
    List<ClassSchedulingCarousel> findByClassSectionId(@Param("classSectionId") UUID classSectionId);

    @Query("""
        select e
        from ClassSchedulingCarousel e
        join fetch e.classScheduling
        join fetch e.classSection
        where e.classScheduling.id = :classSchedulingId
    """)
    List<ClassSchedulingCarousel> findByClassSchedulingId(@Param("classSchedulingId") Integer classSchedulingId);

}
