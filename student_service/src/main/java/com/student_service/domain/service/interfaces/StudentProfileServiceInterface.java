package com.student_service.domain.service.interfaces;

import com.student_service.api.dto.StudentProfile.*;

import java.util.List;
import java.util.UUID;

public interface StudentProfileServiceInterface {

    List<StudentProfileRes> getAll();

    List<StudentProfileRes> getAllByGuardianId(UUID guardianId);

    StudentProfileRes getById(UUID id);

    StudentIdentity getByIdIdentity(UUID id);

    StudentProfileRes create(StudentProfileReq req);

    StudentProfileRes update(UUID id, StudentProfileReq req);

    String delete(UUID id);
}
