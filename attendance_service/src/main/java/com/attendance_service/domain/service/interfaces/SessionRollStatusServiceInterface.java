package com.attendance_service.domain.service.interfaces;

import com.attendance_service.api.dto.SessionRollStatus.SessionRollStatusReq;
import com.attendance_service.api.dto.SessionRollStatus.SessionRollStatusRes;

import java.util.List;

public interface SessionRollStatusServiceInterface {

    List<SessionRollStatusRes> getAll();

    SessionRollStatusRes getById(String id);

    SessionRollStatusRes create(SessionRollStatusReq req);

    SessionRollStatusRes update(String id, SessionRollStatusReq req);

    String delete(String id);
}
