package com.student_service.domain.service;

import com.student_service.api.dto.DeferTicket.*;
import com.student_service.domain.service.interfaces.DeferTicketServiceInterface;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Set;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class DeferTicketService implements DeferTicketServiceInterface {

    @Override
    public Set<DeferTicketRes> getAll() {
        return Set.of();
    }

    @Override
    public DeferTicketRes getById(UUID id) {return null;}

    @Override
    public DeferTicketRes create(DeferTicketReq req) {
        return null;
    }

    @Override
    public DeferTicketRes update(Long id, DeferTicketUpdateReq req) {
        return null;
    }

    @Override
    public String delete(Long id) {
        return "";
    }

}
