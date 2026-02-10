package com.student_service.domain.service;

import com.student_service.api.dto.TermEnrollmentStatusType.*;
import com.student_service.api.mapper.TermEnrollmentStatusTypeMapper;
import com.student_service.domain.entity.TermEnrollmentStatusType;
import com.student_service.domain.repository.TermEnrollmentStatusTypeRepo;
import com.student_service.domain.service.interfaces.TermEnrollmentStatusTypeServiceInterface;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TermEnrollmentStatusTypeService implements TermEnrollmentStatusTypeServiceInterface {

    private final TermEnrollmentStatusTypeRepo testRepo;
    private final TermEnrollmentStatusTypeMapper testMapper;

    @Override
    public Set<TermEnrollmentStatusTypeRes> getAll() {
        return testRepo.findAll()
                .stream()
                .map(testMapper::toRes)
                .collect(Collectors.toSet());
    }

    @Override
    public TermEnrollmentStatusTypeRes getById(String id) {
        return testMapper.toRes(testRepo.getThisEntityIfIdExist(id));
    }

    @Override
    public TermEnrollmentStatusTypeRes create(TermEnrollmentStatusTypeReq req) {
        testRepo.hopeThisIdDoesNotExists(req.getId());
        TermEnrollmentStatusType entity = testMapper.toModel(req);
        TermEnrollmentStatusType saved = testRepo.save(entity);
        return testMapper.toRes(saved);
    }

    @Override
    public TermEnrollmentStatusTypeRes update(String id, TermEnrollmentStatusTypeUpdateReq req) {
        TermEnrollmentStatusType entity = testRepo.getThisEntityIfIdExist(id);
        testMapper.update(entity, req);
        TermEnrollmentStatusType updated = testRepo.save(entity);
        return testMapper.toRes(updated);
    }

    @Override
    public String delete(String id) {
        TermEnrollmentStatusType entity = testRepo.getThisEntityIfIdExist(id);
        testRepo.delete(entity);
        return "Đã xóa " + testRepo.getRepo().name() + " [" + id + "]";
    }
}
