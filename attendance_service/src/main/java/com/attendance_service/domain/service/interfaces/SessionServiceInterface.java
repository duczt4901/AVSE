package com.attendance_service.domain.service.interfaces;

import com.attendance_service.api.dto.Session.SessionReq;
import com.attendance_service.api.dto.Session.SessionRes;

import java.util.List;
import java.util.UUID;

public interface SessionServiceInterface {
    List<SessionRes> getAll();

    SessionRes getById(UUID id);

    SessionRes create(SessionReq req);

    SessionRes update(UUID id, SessionReq req);

    String delete(UUID id);
}
