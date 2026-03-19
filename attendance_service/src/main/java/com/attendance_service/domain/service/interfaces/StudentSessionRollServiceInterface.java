package com.attendance_service.domain.service.interfaces;

import com.attendance_service.api.dto.StudentSessionRoll.StudentSessionRollReq;
import com.attendance_service.api.dto.StudentSessionRoll.StudentSessionRollRes;

import java.util.List;
import java.util.UUID;

public interface StudentSessionRollServiceInterface {

    List<StudentSessionRollRes> getAll();

    StudentSessionRollRes getById(UUID id);

    StudentSessionRollRes create(StudentSessionRollReq req);

    StudentSessionRollRes update(UUID id, StudentSessionRollReq req);

    String delete(UUID id);
}
