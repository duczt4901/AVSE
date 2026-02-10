package com.student_service.domain.service.interfaces;

import com.student_service.api.dto.TermEnrollmentStatusType.TermEnrollmentStatusTypeReq;
import com.student_service.api.dto.TermEnrollmentStatusType.TermEnrollmentStatusTypeRes;
import com.student_service.api.dto.TermEnrollmentStatusType.TermEnrollmentStatusTypeUpdateReq;

import java.util.Set;

public interface TermEnrollmentStatusTypeServiceInterface {

    Set<TermEnrollmentStatusTypeRes> getAll();

    TermEnrollmentStatusTypeRes getById(String id);

    TermEnrollmentStatusTypeRes create(TermEnrollmentStatusTypeReq req);

    TermEnrollmentStatusTypeRes update(String id, TermEnrollmentStatusTypeUpdateReq req);

    String delete(String id);

}
