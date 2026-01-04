package com.academic_service.domain.service;

import com.academic_service.api.dto.Term.TermReq;
import com.academic_service.api.dto.Term.TermRes;
import com.academic_service.api.dto.Term.TermUpdateReq;
import com.academic_service.api.mapper.TermMapper;
import com.academic_service.domain.entity.Term;
import com.academic_service.domain.repository.AcademicYearRepo;
import com.academic_service.domain.repository.SeasonRepo;
import com.academic_service.domain.repository.TermRepo;
import com.academic_service.domain.service.interfaces.TermServiceInterface;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@RequiredArgsConstructor
@Service
public class TermService implements TermServiceInterface {

    private final TermRepo termRepo;
    private final TermMapper termMapper;
    private final SeasonRepo seasonRepo;
    private final AcademicYearRepo academicYearRepo;

    @Override
    @Transactional(readOnly = true)
    public List<TermRes> getAll() {
        return termRepo.findAll()
                .stream()
                .map(termMapper::toRes)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public TermRes getById(UUID id) {
        Term entity = termRepo.getThisEntityIfIdExist(id);
        return termMapper.toRes(entity);
    }

    @Override
    @Transactional
    public TermRes create(TermReq req) {
        Term entity = termMapper.toModel(req);
        entity.setSeason(seasonRepo.getThisEntityIfIdExist(Integer.valueOf(req.getSeasonId())));
        entity.setAcademicYear(academicYearRepo.getThisEntityIfIdExist(req.getYearId()));
        Term saved = termRepo.save(entity);
        return termMapper.toRes(saved);
    }

    @Override
    @Transactional
    public TermRes update(UUID id, TermUpdateReq update) {
        Term entity = termRepo.getThisEntityIfIdExist(id);
        termMapper.update(entity, update);
        entity.setSeason(seasonRepo.getThisEntityIfIdExist(Integer.valueOf(update.getSeasonId())));
        entity.setAcademicYear(academicYearRepo.getThisEntityIfIdExist(update.getYearId()));
        Term saved = termRepo.save(entity);
        return termMapper.toRes(saved);
    }

    @Override
    @Transactional
    public String delete(UUID id) {
        Term entity = termRepo.getThisEntityIfIdExist(id);
        termRepo.delete(entity);
        return "Đã xóa " + termRepo.getRepo().name() + " [" + id + "]";
    }
}