package com.academic_service.domain.service;

import com.academic_service.api.dto.AcademicYear.AcademicYearReq;
import com.academic_service.api.dto.AcademicYear.AcademicYearRes;
import com.academic_service.api.dto.AcademicYear.AcademicYearUpdateReq;
import com.academic_service.api.mapper.AcademicYearMapper;
import com.academic_service.domain.entity.AcademicYear;
import com.academic_service.domain.repository.AcademicYearRepo;
import com.academic_service.domain.service.interfaces.AcademicYearServiceInterface;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@RequiredArgsConstructor
@Service
public class AcademicYearService implements AcademicYearServiceInterface {

    private final AcademicYearRepo academicYearRepo;
    private final AcademicYearMapper academicYearMapper;

    @Override
    @Transactional(readOnly = true)
    public List<AcademicYearRes> getAll() {
        return academicYearRepo.findAll()
                .stream()
                .map(academicYearMapper::toRes)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public AcademicYearRes getById(Integer id) {
        AcademicYear entity = academicYearRepo.getThisEntityIfIdExist(id);
        return academicYearMapper.toRes(entity);
    }

    @Override
    @Transactional
    public AcademicYearRes create(AcademicYearReq req) {
        academicYearRepo.hopeThisIdDoesNotExists(req.getId());
        AcademicYear entity = academicYearMapper.toModel(req);
        AcademicYear saved = academicYearRepo.save(entity);
        return academicYearMapper.toRes(saved);
    }

    @Override
    @Transactional
    public AcademicYearRes update(Integer id, AcademicYearUpdateReq update) {
        AcademicYear entity = academicYearRepo.getThisEntityIfIdExist(id);
        academicYearMapper.update(entity, update);
        AcademicYear saved = academicYearRepo.save(entity);
        return academicYearMapper.toRes(saved);
    }

    @Override
    @Transactional
    public String delete(Integer id) {
        AcademicYear entity = academicYearRepo.getThisEntityIfIdExist(id);
        academicYearRepo.delete(entity);
        return "Đã xóa " + academicYearRepo.getRepo().name() + " [" + id + "]";
    }
}