package com.student_service.domain.service.interfaces;

import com.student_service.api.dto.TermEnrollment.*;

import java.util.List;
import java.util.UUID;

public interface TermEnrollmentServiceInterface {

    List<TermEnrollmentRes> getAll();

    List<TermEnrollmentRes> getAllByStudentProfileId(UUID id);

    List<TermEnrollmentDetailedRes> getAllDetailed();

    TermEnrollmentDetailedRes getById(UUID id);

    TermEnrollmentRes create(TermEnrollmentReq req);

    TermEnrollmentRes update(UUID id, TermEnrollmentUpdateReq req);

    String delete(UUID id);

}
