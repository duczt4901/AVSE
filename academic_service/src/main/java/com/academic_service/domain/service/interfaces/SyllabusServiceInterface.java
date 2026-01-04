package com.academic_service.domain.service.interfaces;

import com.academic_service.api.dto.Syllabus.SyllabusReq;
import com.academic_service.api.dto.Syllabus.SyllabusRes;
import com.academic_service.api.dto.Syllabus.SyllabusUpdateReq;

import java.util.List;
import java.util.UUID;

public interface SyllabusServiceInterface {
    List<SyllabusRes> getAll();

    SyllabusRes getById(UUID courseId);

    SyllabusRes create(SyllabusReq req);

    SyllabusRes update(UUID courseId, SyllabusUpdateReq update);

    String delete(UUID courseId);
}
