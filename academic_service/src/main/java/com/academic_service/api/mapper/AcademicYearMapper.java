package com.academic_service.api.mapper;

import com.academic_service.api.dto.AcademicYear.AcademicYearReq;
import com.academic_service.api.dto.AcademicYear.AcademicYearRes;
import com.academic_service.domain.entity.AcademicYear;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AcademicYearMapper {

    AcademicYear toModel(AcademicYearReq req);

    AcademicYearRes toRes(AcademicYear entity);
}
