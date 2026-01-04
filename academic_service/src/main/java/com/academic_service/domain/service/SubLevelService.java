package com.academic_service.domain.service;

import com.academic_service.api.dto.SubLevel.SubLevelReq;
import com.academic_service.api.dto.SubLevel.SubLevelRes;
import com.academic_service.api.dto.SubLevel.SubLevelUpdateReq;
import com.academic_service.api.mapper.SubLevelMapper;
import com.academic_service.domain.entity.SubLevel;
import com.academic_service.domain.repository.LevelRepo;
import com.academic_service.domain.repository.SubLevelRepo;
import com.academic_service.domain.service.interfaces.SubLevelServiceInterface;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@RequiredArgsConstructor
@Service
public class SubLevelService implements SubLevelServiceInterface {

    private final SubLevelRepo subLevelRepo;
    private final SubLevelMapper subLevelMapper;
    private final LevelRepo levelRepo;

    @Override
    @Transactional(readOnly = true)
    public List<SubLevelRes> getAll() {
        return subLevelRepo.findAll()
                .stream()
                .map(subLevelMapper::toRes)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public SubLevelRes getById(String id) {
        SubLevel entity = subLevelRepo.getThisEntityIfIdExist(id);
        return subLevelMapper.toRes(entity);
    }

    @Override
    @Transactional
    public SubLevelRes create(SubLevelReq req) {
        subLevelRepo.hopeThisIdDoesNotExists(req.getId());

        SubLevel entity = subLevelMapper.toModel(req);
        entity.setLevel(levelRepo.getReferenceById(req.getLevelId()));

        SubLevel saved = subLevelRepo.save(entity);
        return subLevelMapper.toRes(saved);
    }

    @Override
    public SubLevelRes update(String id, SubLevelUpdateReq update) {
        SubLevel entity = subLevelRepo.getThisEntityIfIdExist(id);
        subLevelMapper.update(entity, update);

        if (update.getLevelId() != null) {
            entity.setLevel(levelRepo.getReferenceById(update.getLevelId()));
        }

        SubLevel saved = subLevelRepo.save(entity);
        return subLevelMapper.toRes(saved);
    }

    @Override
    public String delete(String id) {
        SubLevel entity = subLevelRepo.getThisEntityIfIdExist(id);
        subLevelRepo.delete(entity);
        return "Đã xóa " + subLevelRepo.getRepo().name() + " ["+id+"]";
    }
}
