package com.academic_service.domain.service;

import com.academic_service.api.dto.Level.LevelReq;
import com.academic_service.api.dto.Level.LevelRes;
import com.academic_service.api.dto.Level.LevelUpdateReq;
import com.academic_service.api.mapper.LevelMapper;
import com.academic_service.domain.entity.Level;
import com.academic_service.domain.repository.LevelRepo;
import com.academic_service.domain.service.interfaces.LevelServiceInterface;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@RequiredArgsConstructor
@Service
public class LevelService implements LevelServiceInterface {

    private final LevelRepo levelRepo;
    private final LevelMapper levelMapper;

    @Override
    @Transactional(readOnly = true)
    public List<LevelRes> getAll() {
        return levelRepo.findAll()
                .stream()
                .map(levelMapper::toRes)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public LevelRes getById(String id) {
        Level entity = levelRepo.getThisEntityIfIdExist(id);
        return levelMapper.toRes(entity);
    }

    @Override
    @Transactional
    public LevelRes create(LevelReq req) {
        levelRepo.hopeThisIdDoesNotExists(req.getId());
        Level entity = levelMapper.toModel(req);
        Level saved = levelRepo.save(entity);
        return levelMapper.toRes(saved);
    }

    @Override
    @Transactional
    public LevelRes update(String id, LevelUpdateReq update) {
        Level entity = levelRepo.getThisEntityIfIdExist(id);
        levelMapper.update(entity, update);
        Level saved = levelRepo.save(entity);
        return levelMapper.toRes(saved);
    }

    @Override
    @Transactional
    public String delete(String id) {
        Level entity = levelRepo.getThisEntityIfIdExist(id);
        levelRepo.delete(entity);
        return "Đã xóa " + levelRepo.getRepo().name() + " [" + id + "]";
    }
}