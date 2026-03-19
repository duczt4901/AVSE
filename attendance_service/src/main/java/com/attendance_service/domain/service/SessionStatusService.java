package com.attendance_service.domain.service;

import com.attendance_service.api.dto.SessionStatus.SessionStatusReq;
import com.attendance_service.api.dto.SessionStatus.SessionStatusRes;
import com.attendance_service.api.mapper.SessionStatusMapper;
import com.attendance_service.domain.entity.SessionStatus;
import com.attendance_service.domain.repository.SessionStatusRepo;
import com.attendance_service.domain.service.interfaces.SessionStatusServiceInterface;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SessionStatusService implements SessionStatusServiceInterface {

    private final SessionStatusRepo sessionStatusRepo;
    private final SessionStatusMapper sessionStatusMapper;

    @Override
    @Transactional(readOnly = true)
    public List<SessionStatusRes> getAll() {
        return sessionStatusRepo.findAll()
                .stream()
                .map(sessionStatusMapper::toRes)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public SessionStatusRes getById(String id) {
        SessionStatus entity = sessionStatusRepo.getThisEntityIfIdExist(id);
        return sessionStatusMapper.toRes(entity);
    }

    @Override
    @Transactional
    public SessionStatusRes create(SessionStatusReq req) {
        sessionStatusRepo.hopeThisIdDoesNotExists(req.getId());
        SessionStatus entity = sessionStatusMapper.toModel(req);
        SessionStatus saved = sessionStatusRepo.save(entity);
        return sessionStatusMapper.toRes(saved);
    }

    @Override
    @Transactional
    public SessionStatusRes update(String id, SessionStatusReq req) {
        SessionStatus entity = sessionStatusRepo.getThisEntityIfIdExist(id);
        sessionStatusMapper.update(entity, req);
        SessionStatus saved = sessionStatusRepo.save(entity);
        return sessionStatusMapper.toRes(saved);
    }

    @Override
    @Transactional
    public String delete(String id) {
        SessionStatus entity = sessionStatusRepo.getThisEntityIfIdExist(id);
        sessionStatusRepo.delete(entity);
        return "Đã xóa " + sessionStatusRepo.getRepo().name() + " [" + id + "]";
    }
}
