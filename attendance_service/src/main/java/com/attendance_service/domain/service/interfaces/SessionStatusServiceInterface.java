package com.attendance_service.domain.service.interfaces;

import com.attendance_service.api.dto.SessionStatus.SessionStatusReq;
import com.attendance_service.api.dto.SessionStatus.SessionStatusRes;

import java.util.List;

public interface SessionStatusServiceInterface {

    List<SessionStatusRes> getAll();

    SessionStatusRes getById(String id);

    SessionStatusRes create(SessionStatusReq req);

    SessionStatusRes update(String id, SessionStatusReq req);

    String delete(String id);

}
