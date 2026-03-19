package com.attendance_service.domain.service.interfaces;

import com.attendance_service.api.dto.ClassSection.ClassSectionReq;
import com.attendance_service.api.dto.ClassSection.ClassSectionRes;

import java.util.List;
import java.util.UUID;

public interface ClassSectionServiceInterface {
    List<ClassSectionRes> getAll();

    ClassSectionRes getById(UUID id);

    ClassSectionRes create(ClassSectionReq req);

    ClassSectionRes update(UUID id, ClassSectionReq req);

    String delete(UUID id);
}