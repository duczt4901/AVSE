package com.attendance_service.domain.service;

import com.attendance_service.api.dto.ScheduleType.ScheduleTypeReq;
import com.attendance_service.api.dto.ScheduleType.ScheduleTypeRes;
import com.attendance_service.api.mapper.ScheduleTypeMapper;
import com.attendance_service.domain.entity.ScheduleType;
import com.attendance_service.domain.repository.ScheduleTypeRepo;
import com.attendance_service.domain.service.interfaces.ScheduleTypeServiceInterface;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ScheduleTypeService implements ScheduleTypeServiceInterface {

    private final ScheduleTypeRepo scheduleTypeRepo;
    private final ScheduleTypeMapper scheduleTypeMapper;

    @Override
    @Transactional(readOnly = true)
    public List<ScheduleTypeRes> getAll() {
        return scheduleTypeRepo.findAll()
                .stream()
                .map(scheduleTypeMapper::toRes)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public ScheduleTypeRes getById(String id) {
        ScheduleType entity = scheduleTypeRepo.getThisEntityIfIdExist(id);
        return scheduleTypeMapper.toRes(entity);
    }

    @Override
    @Transactional
    public ScheduleTypeRes create(ScheduleTypeReq req) {
        scheduleTypeRepo.hopeThisIdDoesNotExists(req.getId());
        ScheduleType entity = scheduleTypeMapper.toModel(req);
        ScheduleType saved = scheduleTypeRepo.save(entity);
        return scheduleTypeMapper.toRes(saved);
    }

    @Override
    @Transactional
    public ScheduleTypeRes update(String id, ScheduleTypeReq req) {
        ScheduleType entity = scheduleTypeRepo.getThisEntityIfIdExist(id);
        scheduleTypeMapper.update(entity, req);
        ScheduleType saved = scheduleTypeRepo.save(entity);
        return scheduleTypeMapper.toRes(saved);
    }

    @Override
    @Transactional
    public String delete(String id) {
        ScheduleType entity = scheduleTypeRepo.getThisEntityIfIdExist(id);
        scheduleTypeRepo.delete(entity);
        return "Đã xóa " + scheduleTypeRepo.getRepo().name() + " [" + id + "]";
    }
}
