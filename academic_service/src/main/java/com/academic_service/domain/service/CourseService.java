package com.academic_service.domain.service;

import com.academic_service.api.dto.Course.CourseReq;
import com.academic_service.api.dto.Course.CourseRes;
import com.academic_service.api.dto.Course.CourseUpdateReq;
import com.academic_service.api.mapper.CourseMapper;
import com.academic_service.domain.entity.Course;
import com.academic_service.domain.repository.CourseRepo;
import com.academic_service.domain.repository.SubLevelRepo;
import com.academic_service.domain.service.interfaces.CourseServiceInterface;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@RequiredArgsConstructor
@Service
public class CourseService implements CourseServiceInterface {

    private final CourseRepo courseRepo;
    private final CourseMapper courseMapper;
    private final SubLevelRepo subLevelRepo;

    @Override
    @Transactional(readOnly = true)
    public List<CourseRes> getAll() {
        return courseRepo.findAll()
                .stream()
                .map(courseMapper::toRes)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public CourseRes getById(UUID id) {
        Course entity = courseRepo.getThisEntityIfIdExist(id);
        return courseMapper.toRes(entity);
    }

    @Override
    @Transactional
    public CourseRes create(CourseReq req) {
        Course entity = courseMapper.toModel(req);
        entity.setSubLevel(subLevelRepo.getThisEntityIfIdExist(req.getSubLevel()));
        Course saved = courseRepo.save(entity);
        return courseMapper.toRes(saved);
    }

    @Override
    @Transactional
    public CourseRes update(UUID id, CourseUpdateReq update) {
        Course entity = courseRepo.getThisEntityIfIdExist(id);
        courseMapper.update(entity, update);
        entity.setSubLevel(subLevelRepo.getThisEntityIfIdExist(update.getSubLevel()));
        Course saved = courseRepo.save(entity);
        return courseMapper.toRes(saved);
    }

    @Override
    @Transactional
    public String delete(UUID id) {
        Course entity = courseRepo.getThisEntityIfIdExist(id);
        courseRepo.delete(entity);
        return "Đã xóa " + courseRepo.getRepo().name() + "[" + id + "]";
    }
}
