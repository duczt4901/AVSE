package com.student_service.domain.service;

import com.student_service.api.dto.StudentProfile.StudentIdentity;
import com.student_service.api.dto.TermEnrollment.*;
import com.student_service.api.mapper.TermEnrollmentMapper;
import com.student_service.domain.entity.StudentProfile;
import com.student_service.domain.entity.TermEnrollment;
import com.student_service.domain.entity.TermEnrollmentStatusType;
import com.student_service.domain.repository.StudentProfileRepo;
import com.student_service.domain.repository.TermEnrollmentRepo;
import com.student_service.domain.repository.TermEnrollmentStatusTypeRepo;
import com.student_service.domain.service.interfaces.TermEnrollmentServiceInterface;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@AllArgsConstructor
public class TermEnrollmentService implements TermEnrollmentServiceInterface {

    private final TermEnrollmentRepo termEnrollmentRepo;
    private final StudentProfileRepo studentProfileRepo;
    private final TermEnrollmentMapper termEnrollmentMapper;
    private final TermEnrollmentStatusTypeRepo termEnrollmentStatusTypeRepo;

    @Override
    public List<TermEnrollmentRes> getAll() {
        return termEnrollmentRepo.findAll()
                .stream()
                .map(termEnrollmentMapper::toRes)
                .toList();
    }

    @Override
    public List<TermEnrollmentDetailedRes> getAllDetailed() {
        return termEnrollmentRepo.findAll()
                .stream()
                .map(entity -> termEnrollmentMapper.toDetailed(entity, studentProfileRepo.getIdentity(entity.getStudentProfile().getId())))
                .toList();
    }

    @Override
    public List<TermEnrollmentRes> getAllByStudentProfileId(UUID id) {
        return termEnrollmentRepo.findAllByStudentProfileId(id)
                .stream()
                .map(termEnrollmentMapper::toRes)
                .toList();
    }

    @Override
    public TermEnrollmentDetailedRes getById(UUID id) {
        TermEnrollment entity = termEnrollmentRepo.getThisEntityIfIdExist(id);
        StudentIdentity identity = studentProfileRepo.getIdentity(entity.getStudentProfile().getId());
        return termEnrollmentMapper.toDetailed(entity, identity);
    }

    @Override
    public TermEnrollmentRes create(TermEnrollmentReq req) {
        TermEnrollment entity = termEnrollmentMapper.toModel(req);

        TermEnrollmentStatusType status = termEnrollmentStatusTypeRepo.getThisEntityIfIdExist(req.getTermEnrollmentStatusTypeId());
        StudentProfile student = studentProfileRepo.getThisEntityIfIdExist(req.getStudentProfileId());


        entity.setTermEnrollmentStatusType(status);
        entity.setStudentProfile(student);

        TermEnrollment saved = termEnrollmentRepo.save(entity);

        return termEnrollmentMapper.toRes(saved);
    }

    @Override
    public TermEnrollmentRes update(UUID id, TermEnrollmentUpdateReq req) {
        TermEnrollment entity = termEnrollmentRepo.getThisEntityIfIdExist(id);
        termEnrollmentMapper.update(entity, req);

        if (req.getStatusTypeId() != null) entity.setTermEnrollmentStatusType(termEnrollmentStatusTypeRepo.getThisEntityIfIdExist(req.getStatusTypeId()));
        if (req.getStudentProfileId() != null) entity.setStudentProfile(studentProfileRepo.getThisEntityIfIdExist(req.getStudentProfileId()));

        TermEnrollment updated = termEnrollmentRepo.save(entity);

        return termEnrollmentMapper.toRes(updated);
    }

    @Override
    public String delete(UUID id) {
        TermEnrollment entity = termEnrollmentRepo.getThisEntityIfIdExist(id);
        termEnrollmentRepo.delete(entity);
        return "Đã xóa " + termEnrollmentRepo.getRepo().name() + " [" + id + "]";
    }
}
