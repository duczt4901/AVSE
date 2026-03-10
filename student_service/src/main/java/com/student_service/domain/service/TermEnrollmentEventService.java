package com.student_service.domain.service;

import com.student_service.api.dto.TermEnrollmentEvent.*;
import com.student_service.api.mapper.TermEnrollmentEventMapper;
import com.student_service.domain.entity.TermEnrollmentEvent;
import com.student_service.domain.repository.DeferTicketRepo;
import com.student_service.domain.repository.TermEnrollmentEventRepo;
import com.student_service.domain.repository.TermEnrollmentRepo;
import com.student_service.domain.repository.TermEnrollmentStatusTypeRepo;
import com.student_service.domain.service.interfaces.TermEnrollmentEventServiceInterface;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@AllArgsConstructor
public class TermEnrollmentEventService implements TermEnrollmentEventServiceInterface {

    private final TermEnrollmentEventRepo teeRepo;
    private final TermEnrollmentEventMapper teeMapper;
    private final DeferTicketRepo deferTicketRepo;
    private final TermEnrollmentRepo termEnrollmentRepo;
    private final TermEnrollmentStatusTypeRepo termEnrollmentStatusTypeRepo;

    @Override
    public List<TermEnrollmentEventRes> getAll() {
        return teeRepo.findAll().stream().map(teeMapper::toRes).toList();
    }

    @Override
    public TermEnrollmentEventRes getById(UUID id) {
        return teeMapper.toRes(teeRepo.getThisEntityIfIdExist(id));
    }

    @Override
    public TermEnrollmentEventRes create(TermEnrollmentEventReq req) {

        TermEnrollmentEvent entity = teeMapper.toModel(req);

        entity.setDeferTicket(      deferTicketRepo.getThisEntityIfIdExist(req.getDeferTicket()));
        entity.setTermEnrollment(   termEnrollmentRepo.getThisEntityIfIdExist(req.getTermEnrollmentId()));
        entity.setFromStatusType(   termEnrollmentStatusTypeRepo.getThisEntityIfIdExist(req.getFromStatusTypeId()));
        entity.setToStatusType(     termEnrollmentStatusTypeRepo.getThisEntityIfIdExist(req.getToStatusTypeId()));

        TermEnrollmentEvent saved = teeRepo.save(entity);

        return teeMapper.toRes(saved);
    }

    @Override
    public TermEnrollmentEventRes update(TermEnrollmentEventReq req, UUID id) {

        TermEnrollmentEvent entity = teeRepo.getThisEntityIfIdExist(id);

        teeMapper.update(entity, req);

        if (req.getDeferTicket() != null)       entity.setDeferTicket(      deferTicketRepo.getThisEntityIfIdExist(req.getDeferTicket()));
        if (req.getTermEnrollmentId() != null)  entity.setTermEnrollment(   termEnrollmentRepo.getThisEntityIfIdExist(req.getTermEnrollmentId()));
        if (req.getFromStatusTypeId() != null)  entity.setFromStatusType(   termEnrollmentStatusTypeRepo.getThisEntityIfIdExist(req.getFromStatusTypeId()));
        if (req.getToStatusTypeId() != null)    entity.setToStatusType(     termEnrollmentStatusTypeRepo.getThisEntityIfIdExist(req.getToStatusTypeId()));

        TermEnrollmentEvent saved = teeRepo.save(entity);

        return teeMapper.toRes(saved);
    }

    @Override
    public String delete(UUID id) {
        TermEnrollmentEvent entity = teeRepo.getThisEntityIfIdExist(id);
        teeRepo.delete(entity);
        return "Đã xóa " + teeRepo.getRepo().name() + " [" + id + "]";
    }
}
