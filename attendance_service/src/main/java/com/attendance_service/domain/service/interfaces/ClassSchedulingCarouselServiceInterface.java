package com.attendance_service.domain.service.interfaces;

import com.attendance_service.api.dto.ClassSchedulingCarousel.ClassSchedulingCarouselReq;
import com.attendance_service.api.dto.ClassSchedulingCarousel.ClassSchedulingCarouselRes;

import java.util.List;
import java.util.UUID;

public interface ClassSchedulingCarouselServiceInterface {
    List<ClassSchedulingCarouselRes> getAll();

    ClassSchedulingCarouselRes getById(UUID classSectionId, Integer classSchedulingId);

    ClassSchedulingCarouselRes create(ClassSchedulingCarouselReq req);

    ClassSchedulingCarouselRes update(UUID classSectionId, Integer classSchedulingId, ClassSchedulingCarouselReq req);

    String delete(UUID classSectionId, Integer classSchedulingId);
}