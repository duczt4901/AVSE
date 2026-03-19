package com.attendance_service.domain.service;

import com.attendance_service.api.dto.Event.EventReq;
import com.attendance_service.api.dto.Event.EventRes;
import com.attendance_service.api.mapper.EventMapper;
import com.attendance_service.domain.entity.Event;
import com.attendance_service.domain.repository.EventRepo;
import com.attendance_service.domain.service.interfaces.EventServiceInterface;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EventService implements EventServiceInterface {

    private final EventRepo eventRepo;
    private final EventMapper eventMapper;

    @Override
    @Transactional(readOnly = true)
    public List<EventRes> getAll() {
        return eventRepo.findAll()
                .stream()
                .map(eventMapper::toRes)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public EventRes getById(Integer id) {
        Event entity = eventRepo.getThisEntityIfIdExist(id);
        return eventMapper.toRes(entity);
    }

    @Override
    @Transactional
    public EventRes create(EventReq req) {

        Event entity = eventMapper.toModel(req);
        Event saved = eventRepo.save(entity);
        return eventMapper.toRes(saved);
    }

    @Override
    @Transactional
    public EventRes update(Integer id, EventReq req) {
        Event entity = eventRepo.getThisEntityIfIdExist(id);
        eventMapper.update(entity, req);
        Event saved = eventRepo.save(entity);
        return eventMapper.toRes(saved);
    }

    @Override
    @Transactional
    public String delete(Integer id) {
        Event entity = eventRepo.getThisEntityIfIdExist(id);
        eventRepo.delete(entity);
        return "Đã xóa " + eventRepo.getRepo().name() + " [" + id + "]";
    }
}
