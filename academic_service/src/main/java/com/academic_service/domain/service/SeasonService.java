package com.academic_service.domain.service;

import com.academic_service.api.dto.Season.SeasonReq;
import com.academic_service.api.dto.Season.SeasonRes;
import com.academic_service.api.dto.Season.SeasonUpdateReq;
import com.academic_service.api.mapper.SeasonMapper;
import com.academic_service.domain.entity.Season;
import com.academic_service.domain.repository.SeasonRepo;
import com.academic_service.domain.service.interfaces.SeasonServiceInterface;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@RequiredArgsConstructor
@Service
public class SeasonService implements SeasonServiceInterface {

    private final SeasonRepo seasonRepo;
    private final SeasonMapper seasonMapper;

    @Override
    @Transactional(readOnly = true)
    public List<SeasonRes> getAll() {
        return seasonRepo.findAll()
                .stream()
                .map(seasonMapper::toRes)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public SeasonRes getById(Integer id) {
        Season entity = seasonRepo.getThisEntityIfIdExist(id);
        return seasonMapper.toRes(entity);
    }

    @Override
    @Transactional
    public SeasonRes create(SeasonReq req) {
        Season entity = seasonMapper.toModel(req);
        Season saved = seasonRepo.save(entity);
        return seasonMapper.toRes(saved);
    }

    @Override
    @Transactional
    public SeasonRes update(Integer id, SeasonUpdateReq update) {
        Season entity = seasonRepo.getThisEntityIfIdExist(id);
        seasonMapper.update(entity, update);
        Season saved = seasonRepo.save(entity);
        return seasonMapper.toRes(saved);
    }

    @Override
    @Transactional
    public String delete(Integer id) {
        Season entity = seasonRepo.getThisEntityIfIdExist(id);
        seasonRepo.delete(entity);
        return "Đã xóa " + seasonRepo.getRepo().name() + "[" + id + "]";
    }
}