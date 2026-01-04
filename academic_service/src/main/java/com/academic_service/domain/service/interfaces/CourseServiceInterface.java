package com.academic_service.domain.service.interfaces;

import com.academic_service.api.dto.Course.CourseReq;
import com.academic_service.api.dto.Course.CourseRes;
import com.academic_service.api.dto.Course.CourseUpdateReq;

import java.util.List;
import java.util.UUID;

public interface CourseServiceInterface {
    List<CourseRes> getAll();

    CourseRes getById(UUID id);

    CourseRes create(CourseReq req);

    CourseRes update(UUID id, CourseUpdateReq update);

    String delete(UUID id);
}