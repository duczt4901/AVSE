package com.attendance_service.domain.service;

import com.attendance_service.api.dto.ClassSection.ClassSectionReq;
import com.attendance_service.api.dto.ClassSection.ClassSectionRes;
import com.attendance_service.api.mapper.ClassSectionMapper;
import com.attendance_service.domain.entity.ClassSection;
import com.attendance_service.domain.entity.ClassSectionStatus;
import com.attendance_service.domain.repository.ClassSectionRepo;
import com.attendance_service.domain.repository.ClassSectionStatusRepo;
import com.attendance_service.domain.service.interfaces.ClassSectionServiceInterface;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ClassSectionService implements ClassSectionServiceInterface {

    private final ClassSectionRepo classSectionRepo;
    private final ClassSectionStatusRepo classSectionStatusRepo;
    private final ClassSectionMapper classSectionMapper;

    @Override
    @Transactional(readOnly = true)
    public List<ClassSectionRes> getAll() {
        return classSectionRepo.findAll()
                .stream()
                .map(classSectionMapper::toRes)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public ClassSectionRes getById(UUID id) {
        ClassSection entity = classSectionRepo.getThisEntityIfIdExist(id);
        return classSectionMapper.toRes(entity);
    }

    @Override
    @Transactional
    public ClassSectionRes create(ClassSectionReq req) {
        ClassSectionStatus classSectionStatus = classSectionStatusRepo.getThisEntityIfIdExist(req.getClassSectionStatusId());
        ClassSection entity = classSectionMapper.toModel(req);
        entity.setClassSectionStatus(classSectionStatus);
        ClassSection saved = classSectionRepo.save(entity);
        return classSectionMapper.toRes(saved);
    }

    @Override
    @Transactional
    public ClassSectionRes update(UUID id, ClassSectionReq req) {
        ClassSection exists = classSectionRepo.getThisEntityIfIdExist(id);
        ClassSectionStatus classSectionStatus = classSectionStatusRepo.getThisEntityIfIdExist(req.getClassSectionStatusId());
        classSectionMapper.update(exists, req);
        exists.setClassSectionStatus(classSectionStatus);
        ClassSection saved = classSectionRepo.save(exists);
        return classSectionMapper.toRes(saved);
    }

    @Override
    @Transactional
    public String delete(UUID id) {
        ClassSection entity = classSectionRepo.getThisEntityIfIdExist(id);
        classSectionRepo.delete(entity);
        return "Đã xóa " + classSectionRepo.getRepo().name() + " [" + id + "]";
    }
}
