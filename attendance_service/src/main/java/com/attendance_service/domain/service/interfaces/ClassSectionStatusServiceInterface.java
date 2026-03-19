package com.attendance_service.domain.service.interfaces;

import com.attendance_service.api.dto.ClassSectionStatus.ClassSectionStatusReq;
import com.attendance_service.api.dto.ClassSectionStatus.ClassSectionStatusRes;

import java.util.List;

public interface ClassSectionStatusServiceInterface {
    List<ClassSectionStatusRes> getAll();

    ClassSectionStatusRes getById(String id);

    ClassSectionStatusRes create(ClassSectionStatusReq req);

    ClassSectionStatusRes update(String id, ClassSectionStatusReq req);

    String delete(String id);
}