package com.student_service.domain.service;

import com.student_service.api.dto.DeferTicket.*;
import com.student_service.api.mapper.DeferTicketMapper;
import com.student_service.domain.entity.*;
import com.student_service.domain.repository.DeferTicketRepo;
import com.student_service.domain.repository.TermEnrollmentRepo;
import com.student_service.domain.repository.TicketTypeRepo;
import com.student_service.domain.service.interfaces.DeferTicketServiceInterface;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DeferTicketService implements DeferTicketServiceInterface {

    private final DeferTicketRepo deferTicketRepo;
    private final DeferTicketMapper deferTicketMapper;
    private final TermEnrollmentRepo termEnrollmentRepo;
    private final TicketTypeRepo ticketTypeRepo;

    @Override
    public List<DeferTicketRes> getAll() {
        return deferTicketRepo.findAll()
                .stream()
                .map(deferTicketMapper::toRes)
                .toList();
    }

    @Override
    public DeferTicketRes getById(Integer id) {
        return deferTicketMapper.toRes(deferTicketRepo.getThisEntityIfIdExist(id));
    }

    @Override
    public DeferTicketRes create(DeferTicketReq req) {
        DeferTicket entity = deferTicketMapper.toModel(req);

        TermEnrollment enroll = termEnrollmentRepo.getThisEntityIfIdExist(req.getTermEnrollmentId());
        TicketType ticket = ticketTypeRepo.getThisEntityIfIdExist(req.getTicketTypeId());

        entity.setTermEnrollment(enroll);
        entity.setTicketType(ticket);

        DeferTicket saved = deferTicketRepo.save(entity);

        return deferTicketMapper.toRes(saved);
    }

    @Override
    public DeferTicketRes update(Integer id, DeferTicketUpdateReq req) {

        DeferTicket entity = deferTicketRepo.getThisEntityIfIdExist(id);

        if(req.getTermEnrollmentId() != null) entity.setTermEnrollment(termEnrollmentRepo.getThisEntityIfIdExist(req.getTermEnrollmentId()));
        if(req.getTicketTypeId() != null) entity.setTicketType(ticketTypeRepo.getThisEntityIfIdExist(req.getTicketTypeId()));

        deferTicketMapper.update(entity, req);

        DeferTicket updated = deferTicketRepo.save(entity);

        return deferTicketMapper.toRes(updated);
    }

    @Override
    public String delete(Integer id) {
        DeferTicket entity = deferTicketRepo.getThisEntityIfIdExist(id);
        deferTicketRepo.delete(entity);
        return "Đã xóa " + deferTicketRepo.getRepo().name() + " [" + id + "]";
    }

}
