package com.student_service.domain.service.interfaces;

import com.student_service.api.dto.TermEnrollmentEvent.TermEnrollmentEventReq;
import com.student_service.api.dto.TermEnrollmentEvent.TermEnrollmentEventRes;

import java.util.List;

public interface TermEnrollmentEventServiceInterface {

    List<TermEnrollmentEventRes> getAll();

    TermEnrollmentEventRes getById(Long id);

    TermEnrollmentEventRes create(TermEnrollmentEventReq req);

    TermEnrollmentEventRes update(TermEnrollmentEventReq req, Long id);

    String delete(Long id);

}
