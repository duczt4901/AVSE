package com.attendance_service.domain.service;

import com.attendance_service.api.dto.ClassSectionStatus.ClassSectionStatusReq;
import com.attendance_service.api.dto.ClassSectionStatus.ClassSectionStatusRes;
import com.attendance_service.api.mapper.ClassSectionStatusMapper;
import com.attendance_service.domain.entity.ClassSectionStatus;
import com.attendance_service.domain.repository.ClassSectionStatusRepo;
import com.attendance_service.domain.service.interfaces.ClassSectionStatusServiceInterface;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ClassSectionStatusService implements ClassSectionStatusServiceInterface {

    private final ClassSectionStatusRepo classSectionStatusRepo;
    private final ClassSectionStatusMapper classSectionStatusMapper;

    @Override
    @Transactional(readOnly = true)
    public List<ClassSectionStatusRes> getAll() {
        return classSectionStatusRepo.findAll()
                .stream()
                .map(classSectionStatusMapper::toRes)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public ClassSectionStatusRes getById(String id) {
        ClassSectionStatus entity = classSectionStatusRepo.getThisEntityIfIdExist(id);
        return classSectionStatusMapper.toRes(entity);
    }

    @Override
    @Transactional
    public ClassSectionStatusRes create(ClassSectionStatusReq req) {
        classSectionStatusRepo.hopeThisIdDoesNotExists(req.getId());
        ClassSectionStatus entity = classSectionStatusMapper.toModel(req);
        ClassSectionStatus saved = classSectionStatusRepo.save(entity);
        return classSectionStatusMapper.toRes(saved);
    }

    @Override
    @Transactional
    public ClassSectionStatusRes update(String id, ClassSectionStatusReq req) {
        ClassSectionStatus entity = classSectionStatusRepo.getThisEntityIfIdExist(id);
        classSectionStatusMapper.update(entity, req);
        ClassSectionStatus saved = classSectionStatusRepo.save(entity);
        return classSectionStatusMapper.toRes(saved);
    }

    @Override
    @Transactional
    public String delete(String id) {
        ClassSectionStatus entity = classSectionStatusRepo.getThisEntityIfIdExist(id);
        classSectionStatusRepo.delete(entity);
        return "Đã xóa " + classSectionStatusRepo.getRepo().name() + " [" + id + "]";
    }
}
