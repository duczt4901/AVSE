package com.academic_service.domain.repository;

import com.academic_service.domain.entity.Course;
import com.common.jpa.BaseStringIdRepository;
import com.common.jpa.NamedRepository;

public interface CourseRepo extends BaseStringIdRepository<Course>, NamedRepository {
    @Override
    default String entityName(){return "Khóa học";}
}
