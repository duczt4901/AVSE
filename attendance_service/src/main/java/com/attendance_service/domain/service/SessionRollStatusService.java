package com.attendance_service.domain.service;

import com.attendance_service.api.dto.SessionRollStatus.SessionRollStatusReq;
import com.attendance_service.api.dto.SessionRollStatus.SessionRollStatusRes;
import com.attendance_service.api.mapper.SessionRollStatusMapper;
import com.attendance_service.domain.entity.SessionRollStatus;
import com.attendance_service.domain.repository.SessionRollStatusRepo;
import com.attendance_service.domain.service.interfaces.SessionRollStatusServiceInterface;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SessionRollStatusService implements SessionRollStatusServiceInterface {

    private final SessionRollStatusRepo sessionRollStatusRepo;
    private final SessionRollStatusMapper sessionRollStatusMapper;

    @Override
    @Transactional(readOnly = true)
    public List<SessionRollStatusRes> getAll() {
        return sessionRollStatusRepo.findAll()
                .stream()
                .map(sessionRollStatusMapper::toRes)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public SessionRollStatusRes getById(String id) {
        SessionRollStatus entity = sessionRollStatusRepo.getThisEntityIfIdExist(id);
        return sessionRollStatusMapper.toRes(entity);
    }

    @Override
    @Transactional
    public SessionRollStatusRes create(SessionRollStatusReq req) {
        sessionRollStatusRepo.hopeThisIdDoesNotExists(req.getId());
        SessionRollStatus entity = sessionRollStatusMapper.toModel(req);
        SessionRollStatus saved = sessionRollStatusRepo.save(entity);
        return sessionRollStatusMapper.toRes(saved);
    }

    @Override
    @Transactional
    public SessionRollStatusRes update(String id, SessionRollStatusReq req) {
        SessionRollStatus entity = sessionRollStatusRepo.getThisEntityIfIdExist(id);
        sessionRollStatusMapper.update(entity, req);
        SessionRollStatus saved = sessionRollStatusRepo.save(entity);
        return sessionRollStatusMapper.toRes(saved);
    }

    @Override
    @Transactional
    public String delete(String id) {
        SessionRollStatus entity = sessionRollStatusRepo.getThisEntityIfIdExist(id);
        sessionRollStatusRepo.delete(entity);
        return "Đã xóa " + sessionRollStatusRepo.getRepo().name() + " [" + id + "]";
    }
}
