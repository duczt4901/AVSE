package com.attendance_service.api.mapper;

import com.attendance_service.api.dto.ClassSchedulingCarousel.*;
import com.attendance_service.domain.entity.ClassSchedulingCarousel;
import com.attendance_service.domain.entity.Embeded.ClassSchedulingCarouselEmbeddedId;
import com.common.mapper.BaseMapper;
import org.mapstruct.InheritConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface ClassSchedulingCarouselMapper extends BaseMapper {

    @Mapping(target = "id",                 ignore = true)
    @Mapping(target = "classSection",       ignore = true)
    @Mapping(target = "classScheduling",    ignore = true)
    ClassSchedulingCarousel toModel(ClassSchedulingCarouselReq req);

    @Mapping(target = "classSectionId",     source = "id.classSectionId")
    @Mapping(target = "classSchedulingId",  source = "id.classSchedulingId")
    ClassSchedulingCarouselRes toRes(ClassSchedulingCarousel entity);

    @InheritConfiguration(name = "toModel")
    void update(@MappingTarget ClassSchedulingCarousel entity, ClassSchedulingCarouselReq req);
}
