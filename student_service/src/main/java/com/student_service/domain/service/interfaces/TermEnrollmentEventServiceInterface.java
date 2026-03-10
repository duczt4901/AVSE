package com.student_service.domain.service.interfaces;

import com.student_service.api.dto.TermEnrollmentEvent.TermEnrollmentEventReq;
import com.student_service.api.dto.TermEnrollmentEvent.TermEnrollmentEventRes;

import java.util.List;
import java.util.UUID;

public interface TermEnrollmentEventServiceInterface {

    List<TermEnrollmentEventRes> getAll();

    TermEnrollmentEventRes getById(UUID id);

    TermEnrollmentEventRes create(TermEnrollmentEventReq req);

    TermEnrollmentEventRes update(TermEnrollmentEventReq req, UUID id);

    String delete(UUID id);

}
