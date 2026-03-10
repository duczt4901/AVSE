package com.student_service.domain.service;

import com.student_service.api.dto.StudentProfile.*;
import com.student_service.api.mapper.StudentProfileMapper;
import com.student_service.domain.entity.StudentProfile;
import com.student_service.domain.repository.GuardianRepo;
import com.student_service.domain.repository.StudentProfileRepo;
import com.student_service.domain.service.interfaces.StudentProfileServiceInterface;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class StudentProfileService implements StudentProfileServiceInterface {

    private final StudentProfileRepo studentProfileRepo;
    private final StudentProfileMapper studentProfileMapper;
    private final GuardianRepo guardianRepo;

    @Override
    public List<StudentProfileRes> getAll() {
        return studentProfileRepo.findAll()
                .stream()
                .map(studentProfileMapper::toRes)
                .toList();
    }

    @Override
    public List<StudentProfileRes> getAllByGuardianId(UUID guardianId) {
        return studentProfileRepo.findAllByGuardianId(guardianId)
                .stream()
                .map(studentProfileMapper::toRes)
                .toList();
    }

    @Override
    public StudentProfileRes getById(UUID id) {
        StudentProfile entity = studentProfileRepo.getThisEntityIfIdExist(id);
        return studentProfileMapper.toRes(entity);
    }

    @Override
    public StudentIdentity getByIdIdentity(UUID id) {
        StudentProfile entity = studentProfileRepo.getThisEntityIfIdExist(id);
        return studentProfileMapper.toIdentity(entity);
    }

    @Override
    public StudentProfileRes create(StudentProfileReq req) {
        StudentProfile entity = studentProfileMapper.toModel(req);

        if(req.getGuardianId() != null) entity.setGuardian(guardianRepo.getThisEntityIfIdExist(req.getGuardianId()));

        return studentProfileMapper.toRes(studentProfileRepo.save(entity));
    }

    @Override
    public StudentProfileRes update(UUID id, StudentProfileReq req) {
        StudentProfile entity = studentProfileRepo.getThisEntityIfIdExist(id);
        if(req.getGuardianId() != null) entity.setGuardian(guardianRepo.getThisEntityIfIdExist(req.getGuardianId()));
        studentProfileMapper.update(entity, req);
        StudentProfile updated = studentProfileRepo.save(entity);
        return studentProfileMapper.toRes(updated);
    }

    @Override
    public String delete(UUID id) {
        StudentProfile entity = studentProfileRepo.getThisEntityIfIdExist(id);
        studentProfileRepo.delete(entity);
        return "Đã xóa " + studentProfileRepo.getRepo().name() + " [" + id + "]";
    }
}
