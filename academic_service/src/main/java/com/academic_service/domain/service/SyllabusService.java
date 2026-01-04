package com.academic_service.domain.service;

import com.academic_service.api.dto.Syllabus.SyllabusReq;
import com.academic_service.api.dto.Syllabus.SyllabusRes;
import com.academic_service.api.dto.Syllabus.SyllabusUpdateReq;
import com.academic_service.api.mapper.SyllabusMapper;
import com.academic_service.domain.entity.Syllabus;
import com.academic_service.domain.repository.CourseRepo;
import com.academic_service.domain.repository.SyllabusRepo;
import com.academic_service.domain.service.interfaces.SyllabusServiceInterface;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@RequiredArgsConstructor
@Service
public class SyllabusService implements SyllabusServiceInterface {

    private final SyllabusRepo syllabusRepo;
    private final SyllabusMapper syllabusMapper;
    private final CourseRepo courseRepo;

    @Override
    @Transactional(readOnly = true)
    public List<SyllabusRes> getAll() {
        return syllabusRepo.findAll()
                .stream()
                .map(syllabusMapper::toRes)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public SyllabusRes getById(UUID courseId) {
        Syllabus entity = syllabusRepo.getThisEntityIfIdExist(courseId);
        return syllabusMapper.toRes(entity);
    }

    @Override
    @Transactional
    public SyllabusRes create(SyllabusReq req) {
        UUID courseId = UUID.fromString(req.getCourseId());
        syllabusRepo.hopeThisIdDoesNotExists(courseId);
        Syllabus entity = syllabusMapper.toModel(req);
        entity.setCourse(courseRepo.getThisEntityIfIdExist(courseId));
        Syllabus saved = syllabusRepo.save(entity);
        return syllabusMapper.toRes(saved);
    }

    @Override
    @Transactional
    public SyllabusRes update(UUID courseId, SyllabusUpdateReq update) {
        Syllabus entity = syllabusRepo.getThisEntityIfIdExist(courseId);
        syllabusMapper.update(entity, update);
        Syllabus saved = syllabusRepo.save(entity);
        return syllabusMapper.toRes(saved);
    }

    @Override
    @Transactional
    public String delete(UUID courseId) {
        Syllabus entity = syllabusRepo.getThisEntityIfIdExist(courseId);
        syllabusRepo.delete(entity);
        return "Đã xóa " + syllabusRepo.getRepo().name() + " [" + courseId + "]";
    }
}