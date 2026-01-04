package com.academic_service.domain.service.interfaces;

import com.academic_service.api.dto.AcademicYear.AcademicYearReq;
import com.academic_service.api.dto.AcademicYear.AcademicYearRes;
import com.academic_service.api.dto.AcademicYear.AcademicYearUpdateReq;

import java.util.List;

public interface AcademicYearServiceInterface {
    List<AcademicYearRes> getAll();

    AcademicYearRes getById(Integer id);

    AcademicYearRes create(AcademicYearReq req);

    AcademicYearRes update(Integer id, AcademicYearUpdateReq update);

    String delete(Integer id);
}