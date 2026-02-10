package com.student_service.domain.service;

import com.student_service.api.dto.TicketType.*;
import com.student_service.api.mapper.TicketTypeMapper;
import com.student_service.domain.entity.TicketType;
import com.student_service.domain.repository.TicketTypeRepo;
import com.student_service.domain.service.interfaces.TicketTypeServiceInterface;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TicketTypeService implements TicketTypeServiceInterface {

    private final TicketTypeRepo ticketTypeRepo;
    private final TicketTypeMapper ticketTypeMapper;

    @Override
    public Set<TicketTypeRes> getAll() {
        return ticketTypeRepo.findAll()
                .stream()
                .map(ticketTypeMapper::toRes)
                .collect(Collectors.toSet());
    }

    @Override
    public TicketTypeRes getById(String id) {
        return ticketTypeMapper.toRes(ticketTypeRepo.getThisEntityIfIdExist(id));
    }

    @Override
    public TicketTypeRes create(TicketTypeReq req) {
        ticketTypeRepo.hopeThisIdDoesNotExists(req.getId());
        TicketType entity = ticketTypeMapper.toModel(req);
        TicketType saved = ticketTypeRepo.save(entity);
        return ticketTypeMapper.toRes(saved);
    }

    @Override
    public TicketTypeRes update(String id, TicketTypeUpdateReq req) {
        TicketType entity = ticketTypeRepo.getThisEntityIfIdExist(id);
        ticketTypeMapper.update(entity, req);
        TicketType saved = ticketTypeRepo.save(entity);
        return ticketTypeMapper.toRes(saved);
    }

    @Override
    public String delete(String id) {
        TicketType entity = ticketTypeRepo.getThisEntityIfIdExist(id);
        ticketTypeRepo.delete(entity);
        return "Đã xóa " + ticketTypeRepo.getRepo().name() + " [" + id + "]";
    }
}
