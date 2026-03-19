package com.attendance_service.domain.service;

import com.attendance_service.api.dto.TeacherSessionRoll.TeacherSessionRollReq;
import com.attendance_service.api.dto.TeacherSessionRoll.TeacherSessionRollRes;
import com.attendance_service.api.mapper.TeacherSessionRollMapper;
import com.attendance_service.domain.entity.Session;
import com.attendance_service.domain.entity.SessionRollStatus;
import com.attendance_service.domain.entity.TeacherSessionRoll;
import com.attendance_service.domain.repository.SessionRepo;
import com.attendance_service.domain.repository.SessionRollStatusRepo;
import com.attendance_service.domain.repository.TeacherSessionRollRepo;
import com.attendance_service.domain.service.interfaces.TeacherSessionRollServiceInterface;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TeacherSessionRollService implements TeacherSessionRollServiceInterface {

    private final TeacherSessionRollRepo teacherSessionRollRepo;
    private final SessionRollStatusRepo sessionRollStatusRepo;
    private final SessionRepo sessionRepo;
    private final TeacherSessionRollMapper teacherSessionRollMapper;

    @Override
    @Transactional(readOnly = true)
    public List<TeacherSessionRollRes> getAll() {
        return teacherSessionRollRepo.findAll()
                .stream()
                .map(teacherSessionRollMapper::toRes)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public TeacherSessionRollRes getById(UUID id) {
        TeacherSessionRoll entity = teacherSessionRollRepo.getThisEntityIfIdExist(id);
        return teacherSessionRollMapper.toRes(entity);
    }

    @Override
    @Transactional
    public TeacherSessionRollRes create(TeacherSessionRollReq req) {
        SessionRollStatus sessionRollStatus = sessionRollStatusRepo.getThisEntityIfIdExist(req.getSessionRollStatusId());
        Session session = sessionRepo.getThisEntityIfIdExist(req.getSessionId());

        TeacherSessionRoll entity = teacherSessionRollMapper.toModel(req);
        entity.setSessionRollStatus(sessionRollStatus);
        entity.setSession(session);

        TeacherSessionRoll saved = teacherSessionRollRepo.save(entity);
        return teacherSessionRollMapper.toRes(saved);
    }

    @Override
    @Transactional
    public TeacherSessionRollRes update(UUID id, TeacherSessionRollReq req) {
        TeacherSessionRoll exists = teacherSessionRollRepo.getThisEntityIfIdExist(id);
        SessionRollStatus sessionRollStatus = sessionRollStatusRepo.getThisEntityIfIdExist(req.getSessionRollStatusId());
        Session session = sessionRepo.getThisEntityIfIdExist(req.getSessionId());

        teacherSessionRollMapper.update(exists, req);
        exists.setSessionRollStatus(sessionRollStatus);
        exists.setSession(session);

        TeacherSessionRoll saved = teacherSessionRollRepo.save(exists);
        return teacherSessionRollMapper.toRes(saved);
    }

    @Override
    @Transactional
    public String delete(UUID id) {
        TeacherSessionRoll entity = teacherSessionRollRepo.getThisEntityIfIdExist(id);
        teacherSessionRollRepo.delete(entity);
        return "Đã xóa " + teacherSessionRollRepo.getRepo().name() + " [" + id + "]";
    }
}
