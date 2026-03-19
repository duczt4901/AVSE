package com.attendance_service.domain.service;

import com.attendance_service.api.dto.StudentSessionRoll.StudentSessionRollReq;
import com.attendance_service.api.dto.StudentSessionRoll.StudentSessionRollRes;
import com.attendance_service.api.mapper.StudentSessionRollMapper;
import com.attendance_service.domain.entity.Session;
import com.attendance_service.domain.entity.SessionRollStatus;
import com.attendance_service.domain.entity.StudentSessionRoll;
import com.attendance_service.domain.repository.SessionRepo;
import com.attendance_service.domain.repository.SessionRollStatusRepo;
import com.attendance_service.domain.repository.StudentSessionRollRepo;
import com.attendance_service.domain.service.interfaces.StudentSessionRollServiceInterface;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class StudentSessionRollService implements StudentSessionRollServiceInterface {

    private final StudentSessionRollRepo repo;
    private final SessionRollStatusRepo sessionRollStatusRepo;
    private final SessionRepo sessionRepo;
    private final StudentSessionRollMapper studentSessionRollMapper;

    @Override
    @Transactional(readOnly = true)
    public List<StudentSessionRollRes> getAll() {
        return repo.findAll()
                .stream()
                .map(studentSessionRollMapper::toRes)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public StudentSessionRollRes getById(UUID id) {
        StudentSessionRoll entity = repo.getThisEntityIfIdExist(id);
        return studentSessionRollMapper.toRes(entity);
    }

    @Override
    @Transactional
    public StudentSessionRollRes create(StudentSessionRollReq req) {

        SessionRollStatus sessionRollStatus = sessionRollStatusRepo.getThisEntityIfIdExist(req.getSessionRollStatusId());
        Session session = sessionRepo.getThisEntityIfIdExist(req.getSessionId());
        Session makeupSession = req.getMakeupSessionId() == null
                ? null
                : sessionRepo.getThisEntityIfIdExist(req.getMakeupSessionId()
        );

        StudentSessionRoll entity = studentSessionRollMapper.toModel(req);

        entity.setSessionRollStatus(sessionRollStatus);
        entity.setSession(session);
        entity.setMakeupSession(makeupSession);

        StudentSessionRoll saved = repo.save(entity);
        return studentSessionRollMapper.toRes(saved);
    }

    @Override
    @Transactional
    public StudentSessionRollRes update(UUID id, StudentSessionRollReq req) {

        SessionRollStatus sessionRollStatus = sessionRollStatusRepo.getThisEntityIfIdExist(req.getSessionRollStatusId());
        Session session = sessionRepo.getThisEntityIfIdExist(req.getSessionId());
        Session makeupSession = req.getMakeupSessionId() == null
                ? null
                : sessionRepo.getThisEntityIfIdExist(req.getMakeupSessionId()
        );

        StudentSessionRoll exists = repo.getThisEntityIfIdExist(id);

        studentSessionRollMapper.update(exists, req);

        exists.setSessionRollStatus(sessionRollStatus);
        exists.setSession(session);
        exists.setMakeupSession(makeupSession);

        StudentSessionRoll saved = repo.save(exists);
        return studentSessionRollMapper.toRes(saved);
    }

    @Override
    @Transactional
    public String delete(UUID id) {
        StudentSessionRoll entity = repo.getThisEntityIfIdExist(id);
        repo.delete(entity);
        return "Đã xóa " + repo.getRepo().name() + " [" + id + "]";
    }
}
