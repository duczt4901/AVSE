package com.attendance_service.domain.service;

import com.attendance_service.api.dto.Schedule.ScheduleReq;
import com.attendance_service.api.dto.Schedule.ScheduleRes;
import com.attendance_service.api.mapper.ScheduleMapper;
import com.attendance_service.domain.entity.Event;
import com.attendance_service.domain.entity.Schedule;
import com.attendance_service.domain.entity.ScheduleType;
import com.attendance_service.domain.repository.EventRepo;
import com.attendance_service.domain.repository.ScheduleRepo;
import com.attendance_service.domain.repository.ScheduleTypeRepo;
import com.attendance_service.domain.service.interfaces.ScheduleServiceInterface;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ScheduleService implements ScheduleServiceInterface {

    private final ScheduleRepo scheduleRepo;
    private final ScheduleTypeRepo scheduleTypeRepo;
    private final EventRepo eventRepo;
    private final ScheduleMapper scheduleMapper;

    @Override
    @Transactional(readOnly = true)
    public List<ScheduleRes> getAll() {
        return scheduleRepo.findAll()
                .stream()
                .map(scheduleMapper::toRes)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public ScheduleRes getById(UUID id) {
        Schedule entity = scheduleRepo.getThisEntityIfIdExist(id);
        return scheduleMapper.toRes(entity);
    }

    @Override
    @Transactional
    public ScheduleRes create(ScheduleReq req) {
        ScheduleType scheduleType = scheduleTypeRepo.getThisEntityIfIdExist(req.getScheduleTypeId());
        Event event = req.getEventId() == null ? null : eventRepo.getThisEntityIfIdExist(req.getEventId());

        Schedule entity = scheduleMapper.toModel(req);
        entity.setScheduleType(scheduleType);
        entity.setEvent(event);

        Schedule saved = scheduleRepo.save(entity);
        return scheduleMapper.toRes(saved);
    }

    @Override
    @Transactional
    public ScheduleRes update(UUID id, ScheduleReq req) {
        Schedule exists = scheduleRepo.getThisEntityIfIdExist(id);
        ScheduleType scheduleType = scheduleTypeRepo.getThisEntityIfIdExist(req.getScheduleTypeId());
        Event event = req.getEventId() == null ? null : eventRepo.getThisEntityIfIdExist(req.getEventId());

        scheduleMapper.update(exists, req);
        exists.setScheduleType(scheduleType);
        exists.setEvent(event);

        Schedule saved = scheduleRepo.save(exists);
        return scheduleMapper.toRes(saved);
    }

    @Override
    @Transactional
    public String delete(UUID id) {
        Schedule entity = scheduleRepo.getThisEntityIfIdExist(id);
        scheduleRepo.delete(entity);
        return "Đã xóa " + scheduleRepo.getRepo().name() + " [" + id + "]";
    }
}
