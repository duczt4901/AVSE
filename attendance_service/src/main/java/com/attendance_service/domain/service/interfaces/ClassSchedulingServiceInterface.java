package com.attendance_service.domain.service.interfaces;

import com.attendance_service.api.dto.ClassScheduling.ClassSchedulingReq;
import com.attendance_service.api.dto.ClassScheduling.ClassSchedulingRes;

import java.util.List;

public interface ClassSchedulingServiceInterface {
    List<ClassSchedulingRes> getAll();

    ClassSchedulingRes getById(String id);

    ClassSchedulingRes create(ClassSchedulingReq req);

    ClassSchedulingRes update(String id, ClassSchedulingReq req);

    String delete(String id);
}