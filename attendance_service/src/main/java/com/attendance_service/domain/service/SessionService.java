package com.attendance_service.domain.service;

import com.attendance_service.api.dto.Session.SessionReq;
import com.attendance_service.api.dto.Session.SessionRes;
import com.attendance_service.api.mapper.SessionMapper;
import com.attendance_service.domain.entity.ClassSection;
import com.attendance_service.domain.entity.Schedule;
import com.attendance_service.domain.entity.Session;
import com.attendance_service.domain.entity.SessionStatus;
import com.attendance_service.domain.repository.ClassSectionRepo;
import com.attendance_service.domain.repository.ScheduleRepo;
import com.attendance_service.domain.repository.SessionRepo;
import com.attendance_service.domain.repository.SessionStatusRepo;
import com.attendance_service.domain.service.interfaces.SessionServiceInterface;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class SessionService implements SessionServiceInterface {

    private final SessionRepo sessionRepo;
    private final ClassSectionRepo classSectionRepo;
    private final ScheduleRepo scheduleRepo;
    private final SessionStatusRepo sessionStatusRepo;
    private final SessionMapper sessionMapper;

    @Override
    @Transactional(readOnly = true)
    public List<SessionRes> getAll() {
        return sessionRepo.findAll()
                .stream()
                .map(sessionMapper::toRes)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public SessionRes getById(UUID id) {
        Session entity = sessionRepo.getThisEntityIfIdExist(id);
        return sessionMapper.toRes(entity);
    }

    @Override
    @Transactional
    public SessionRes create(SessionReq req) {
        ClassSection classSection = classSectionRepo.getThisEntityIfIdExist(req.getClassSectionId());
        Schedule schedule = scheduleRepo.getThisEntityIfIdExist(req.getScheduleId());
        SessionStatus sessionStatus = sessionStatusRepo.getThisEntityIfIdExist(req.getSessionStatusId());
        Session makeupSession = req.getMakeupSessionId() == null
                ? null
                : sessionRepo.getThisEntityIfIdExist(req.getMakeupSessionId()
        );

        Session entity = sessionMapper.toModel(req);

        entity.setClassSection(classSection);
        entity.setSchedule(schedule);
        entity.setSessionStatus(sessionStatus);
        entity.setMakeupSession(makeupSession);

        Session saved = sessionRepo.save(entity);
        return sessionMapper.toRes(saved);
    }

    @Override
    @Transactional
    public SessionRes update(UUID id, SessionReq req) {
        Session exists = sessionRepo.getThisEntityIfIdExist(id);
        ClassSection classSection = classSectionRepo.getThisEntityIfIdExist(req.getClassSectionId());
        Schedule schedule = scheduleRepo.getThisEntityIfIdExist(req.getScheduleId());
        SessionStatus sessionStatus = sessionStatusRepo.getThisEntityIfIdExist(req.getSessionStatusId());
        Session makeupSession = req.getMakeupSessionId() == null
                ? null
                : sessionRepo.getThisEntityIfIdExist(req.getMakeupSessionId()
        );

        sessionMapper.update(exists, req);

        exists.setClassSection(classSection);
        exists.setSchedule(schedule);
        exists.setSessionStatus(sessionStatus);
        exists.setMakeupSession(makeupSession);

        Session saved = sessionRepo.save(exists);
        return sessionMapper.toRes(saved);
    }

    @Override
    @Transactional
    public String delete(UUID id) {
        Session entity = sessionRepo.getThisEntityIfIdExist(id);
        sessionRepo.delete(entity);
        return "Đã xóa " + sessionRepo.getRepo().name() + " [" + id + "]";
    }
}
