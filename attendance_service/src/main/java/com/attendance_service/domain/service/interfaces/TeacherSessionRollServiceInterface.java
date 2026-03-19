package com.attendance_service.domain.service.interfaces;

import com.attendance_service.api.dto.TeacherSessionRoll.TeacherSessionRollReq;
import com.attendance_service.api.dto.TeacherSessionRoll.TeacherSessionRollRes;

import java.util.List;
import java.util.UUID;

public interface TeacherSessionRollServiceInterface {

    List<TeacherSessionRollRes> getAll();

    TeacherSessionRollRes getById(UUID id);

    TeacherSessionRollRes create(TeacherSessionRollReq req);

    TeacherSessionRollRes update(UUID id, TeacherSessionRollReq req);

    String delete(UUID id);
}
