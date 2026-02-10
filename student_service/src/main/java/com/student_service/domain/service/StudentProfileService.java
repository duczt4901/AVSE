package com.student_service.domain.service;

import com.student_service.api.dto.StudentProfile.StudentIdentity;
import com.student_service.api.dto.StudentProfile.StudentProfileReq;
import com.student_service.api.dto.StudentProfile.StudentProfileRes;
import com.student_service.api.mapper.StudentProfileMapper;
import com.student_service.domain.entity.Guardian;
import com.student_service.domain.entity.StudentProfile;
import com.student_service.domain.repository.StudentProfileRepo;
import com.student_service.domain.service.interfaces.StudentProfileServiceInterface;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class StudentProfileService implements StudentProfileServiceInterface {

    private final StudentProfileRepo studentProfileRepo;
    private final StudentProfileMapper studentProfileMapper;

    @Override
    public Set<StudentProfileRes> getAll() {
        return studentProfileRepo.findAll()
                .stream()
                .map(studentProfileMapper::toRes)
                .collect(Collectors.toSet());
    }

    @Override
    public Set<StudentProfileRes> getAllByGuardianId(UUID guardianId) {
        return studentProfileRepo.findAllByGuardianId(guardianId)
                .stream()
                .map(studentProfileMapper::toRes)
                .collect(Collectors.toSet());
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
        StudentProfile saved = studentProfileRepo.save(studentProfileMapper.toModel(req));
        return studentProfileMapper.toRes(saved);
    }

    @Override
    public StudentProfileRes update(UUID id, StudentProfileReq req) {
        StudentProfile entity = studentProfileRepo.getThisEntityIfIdExist(id);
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
