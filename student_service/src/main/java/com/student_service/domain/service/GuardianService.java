package com.student_service.domain.service;

import com.student_service.api.dto.Guardian.*;
import com.student_service.api.dto.StudentProfile.StudentIdentity;
import com.student_service.api.mapper.GuardianMapper;
import com.student_service.api.mapper.StudentProfileMapper;
import com.student_service.domain.entity.Guardian;
import com.student_service.domain.repository.GuardianRepo;
import com.student_service.domain.repository.StudentProfileRepo;
import com.student_service.domain.service.interfaces.GuardianServiceInterface;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class GuardianService implements GuardianServiceInterface {

    private final GuardianRepo guardianRepo;
    private final GuardianMapper guardianMapper;
    private final StudentProfileRepo studentProfileRepo;
    private final StudentProfileMapper studentProfileMapper;

    @Override
    public List<GuardianRes> getAll() {
        return guardianRepo.findAll()
                .stream()
                .map(guardianMapper::toRes)
                .toList();
    }

    @Override
    public GuardianRes getById(UUID id) {
        Guardian entity = guardianRepo.getThisEntityIfIdExist(id);
        return guardianMapper.toRes(entity);
    }

    @Override
    public GuardianDetailedRes getByIdDetailed(UUID id) {
        Guardian entity = guardianRepo.getThisEntityIfIdExist(id);
        Set<StudentIdentity> studentProfiles = studentProfileRepo.findAllByGuardianId(id)
                .stream()
                .map(studentProfileMapper::toIdentity)
                .collect(Collectors.toSet());
        return guardianMapper.toDetailed(entity, studentProfiles);
    }

    @Override
    public GuardianRes create(GuardianReq req) {
        Guardian saved = guardianRepo.save(guardianMapper.toModel(req));
        return guardianMapper.toRes(saved);
    }

    @Override
    public GuardianRes update(UUID id, GuardianReq req) {
        Guardian exists = guardianRepo.getThisEntityIfIdExist(id);
        guardianMapper.update(exists, req);
        Guardian updated = guardianRepo.save(exists);
        return guardianMapper.toRes(updated);
    }

    @Override
    public String delete(UUID id) {
        Guardian entity = guardianRepo.getThisEntityIfIdExist(id);
        guardianRepo.delete(entity);
        return "Đã xóa " + guardianRepo.getRepo().name() + " [" + id + "]";
    }
}
