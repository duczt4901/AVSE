package com.attendance_service.domain.service;

import com.attendance_service.api.dto.ClassSchedulingCarousel.ClassSchedulingCarouselReq;
import com.attendance_service.api.dto.ClassSchedulingCarousel.ClassSchedulingCarouselRes;
import com.attendance_service.api.mapper.ClassSchedulingCarouselMapper;
import com.attendance_service.domain.entity.ClassScheduling;
import com.attendance_service.domain.entity.ClassSchedulingCarousel;
import com.attendance_service.domain.entity.ClassSection;
import com.attendance_service.domain.entity.Embeded.ClassSchedulingCarouselEmbeddedId;
import com.attendance_service.domain.repository.ClassSchedulingCarouselRepo;
import com.attendance_service.domain.repository.ClassSchedulingRepo;
import com.attendance_service.domain.repository.ClassSectionRepo;
import com.attendance_service.domain.service.interfaces.ClassSchedulingCarouselServiceInterface;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ClassSchedulingCarouselService implements ClassSchedulingCarouselServiceInterface {

    private final ClassSchedulingCarouselRepo classSchedulingCarouselRepo;
    private final ClassSectionRepo classSectionRepo;
    private final ClassSchedulingRepo classSchedulingRepo;
    private final ClassSchedulingCarouselMapper classSchedulingCarouselMapper;

    @Override
    @Transactional(readOnly = true)
    public List<ClassSchedulingCarouselRes> getAll() {
        return classSchedulingCarouselRepo.findAll()
                .stream()
                .map(classSchedulingCarouselMapper::toRes)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public ClassSchedulingCarouselRes getById(UUID classSectionId, Integer classSchedulingId) {
        ClassSchedulingCarouselEmbeddedId id = buildId(classSectionId, classSchedulingId);
        ClassSchedulingCarousel entity = classSchedulingCarouselRepo.getThisEntityIfIdExist(id);
        return classSchedulingCarouselMapper.toRes(entity);
    }

    @Override
    @Transactional
    public ClassSchedulingCarouselRes create(ClassSchedulingCarouselReq req) {
        ClassSchedulingCarouselEmbeddedId id = buildId(req.getClassSectionId(), req.getClassSchedulingId());
        classSchedulingCarouselRepo.hopeThisIdDoesNotExists(id);

        ClassSection classSection = classSectionRepo.getThisEntityIfIdExist(req.getClassSectionId());
        ClassScheduling classScheduling = classSchedulingRepo.getThisEntityIfIdExist(String.valueOf(req.getClassSchedulingId()));

        ClassSchedulingCarousel entity = classSchedulingCarouselMapper.toModel(req);
        entity.setId(id);
        entity.setClassSection(classSection);
        entity.setClassScheduling(classScheduling);

        ClassSchedulingCarousel saved = classSchedulingCarouselRepo.save(entity);
        return classSchedulingCarouselMapper.toRes(saved);
    }

    @Override
    @Transactional
    public ClassSchedulingCarouselRes update(UUID classSectionId, Integer classSchedulingId, ClassSchedulingCarouselReq req) {
        ClassSchedulingCarouselEmbeddedId id = buildId(classSectionId, classSchedulingId);
        ClassSchedulingCarousel exists = classSchedulingCarouselRepo.getThisEntityIfIdExist(id);

        ClassSection classSection = classSectionRepo.getThisEntityIfIdExist(req.getClassSectionId());
        ClassScheduling classScheduling = classSchedulingRepo.getThisEntityIfIdExist(String.valueOf(req.getClassSchedulingId()));

        classSchedulingCarouselMapper.update(exists, req);
        exists.setId(buildId(req.getClassSectionId(), req.getClassSchedulingId()));
        exists.setClassSection(classSection);
        exists.setClassScheduling(classScheduling);

        ClassSchedulingCarousel saved = classSchedulingCarouselRepo.save(exists);
        return classSchedulingCarouselMapper.toRes(saved);
    }

    @Override
    @Transactional
    public String delete(UUID classSectionId, Integer classSchedulingId) {
        ClassSchedulingCarouselEmbeddedId id = buildId(classSectionId, classSchedulingId);
        ClassSchedulingCarousel entity = classSchedulingCarouselRepo.getThisEntityIfIdExist(id);
        classSchedulingCarouselRepo.delete(entity);
        return "Đã xóa " + classSchedulingCarouselRepo.getRepo().name() + " [" + classSectionId + ", " + classSchedulingId + "]";
    }

    private ClassSchedulingCarouselEmbeddedId buildId(UUID classSectionId, Integer classSchedulingId) {
        return ClassSchedulingCarouselEmbeddedId.builder()
                .classSectionId(classSectionId)
                .classSchedulingId(classSchedulingId)
                .build();
    }
}
