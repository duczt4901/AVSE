package com.academic_service.api.mapper;

import com.academic_service.api.dto.Course.CourseReq;
import com.academic_service.api.dto.Course.CourseRes;
import com.academic_service.domain.entity.Course;
import com.common.mapper.BaseMapper;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CourseMapper extends BaseMapper {

    @Mapping(target = "id", ignore = true)
    Course toModel(CourseReq req);

    @Mapping(target = "subLevelId", source = "subLevel.id")
    CourseRes toRes(Course entity);

    void update(Course entity, CourseReq req);
}
