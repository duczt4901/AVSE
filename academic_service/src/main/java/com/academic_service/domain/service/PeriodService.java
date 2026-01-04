package com.academic_service.domain.service;

import com.academic_service.api.dto.Period.PeriodReq;
import com.academic_service.api.dto.Period.PeriodRes;
import com.academic_service.api.dto.Period.PeriodUpdateReq;
import com.academic_service.api.mapper.PeriodMapper;
import com.academic_service.domain.entity.Period;
import com.academic_service.domain.repository.PeriodRepo;
import com.academic_service.domain.service.interfaces.PeriodServiceInterface;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@RequiredArgsConstructor
@Service
public class PeriodService implements PeriodServiceInterface {

    private final PeriodRepo periodRepo;
    private final PeriodMapper periodMapper;

    @Override
    @Transactional(readOnly = true)
    public List<PeriodRes> getAll() {
        return periodRepo.findAll()
                .stream()
                .map(periodMapper::toRes)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public PeriodRes getById(String id) {
        Period entity = periodRepo.getThisEntityIfIdExist(id);
        return periodMapper.toRes(entity);
    }

    @Override
    @Transactional
    public PeriodRes create(PeriodReq req) {
        periodRepo.hopeThisIdDoesNotExists(req.getId());
        Period entity = periodMapper.toModel(req);
        Period saved = periodRepo.save(entity);
        return periodMapper.toRes(saved);
    }

    @Override
    @Transactional
    public PeriodRes update(String id, PeriodUpdateReq update) {
        Period entity = periodRepo.getThisEntityIfIdExist(id);
        periodMapper.update(entity, update);
        Period saved = periodRepo.save(entity);
        return periodMapper.toRes(saved);
    }

    @Override
    @Transactional
    public String delete(String id) {
        Period entity = periodRepo.getThisEntityIfIdExist(id);
        periodRepo.delete(entity);
        return "Đã xóa " + periodRepo.getRepo().name() + " [" + id + "]";
    }
}