package com.academic_service.domain.repository;

import com.academic_service.domain.entity.Course;
import com.common.jpa.BaseRepository;
import com.common.jpa.NamedRepository;

import java.util.UUID;

public interface CourseRepo extends BaseRepository<Course, UUID>, NamedRepository {
    @Override
    default String name(){return "Khóa học";}

    @Override
    default String entity(){return "Course";}
}
