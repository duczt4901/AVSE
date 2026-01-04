package com.academic_service.domain.service;

import com.academic_service.api.dto.SyllabusItem.SyllabusItemReq;
import com.academic_service.api.dto.SyllabusItem.SyllabusItemRes;
import com.academic_service.api.dto.SyllabusItem.SyllabusItemUpdateReq;
import com.academic_service.api.mapper.SyllabusItemMapper;
import com.academic_service.domain.entity.ResourceRef;
import com.academic_service.domain.entity.SyllabusItem;
import com.academic_service.domain.repository.ResourceRefRepo;
import com.academic_service.domain.repository.SyllabusItemRepo;
import com.academic_service.domain.repository.SyllabusRepo;
import com.academic_service.domain.service.interfaces.SyllabusItemServiceInterface;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@RequiredArgsConstructor
@Service
public class SyllabusItemService implements SyllabusItemServiceInterface {

    private final SyllabusItemRepo syllabusItemRepo;
    private final SyllabusItemMapper syllabusItemMapper;
    private final SyllabusRepo syllabusRepo;
    private final ResourceRefRepo resourceRefRepo;

    @Override
    @Transactional(readOnly = true)
    public List<SyllabusItemRes> getAll() {
        return syllabusItemRepo.findAll()
                .stream()
                .map(syllabusItemMapper::toRes)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public SyllabusItemRes getById(UUID id) {
        SyllabusItem entity = syllabusItemRepo.getThisEntityIfIdExist(id);
        return syllabusItemMapper.toRes(entity);
    }

    @Override
    @Transactional
    public SyllabusItemRes create(SyllabusItemReq req) {
        SyllabusItem entity = syllabusItemMapper.toModel(req);
        entity.setSyllabus(syllabusRepo.getThisEntityIfIdExist(UUID.fromString(req.getSyllabusId())));
        if (req.getResourceRefId() != null) {
            ResourceRef resourceRef = resourceRefRepo.getThisEntityIfIdExist(req.getResourceRefId());
            entity.setResource(resourceRef);
        }
        SyllabusItem saved = syllabusItemRepo.save(entity);
        return syllabusItemMapper.toRes(saved);
    }

    @Override
    @Transactional
    public SyllabusItemRes update(UUID id, SyllabusItemUpdateReq update) {
        SyllabusItem entity = syllabusItemRepo.getThisEntityIfIdExist(id);
        syllabusItemMapper.update(entity, update);
        if (update.getResourceRefId() != null) {
            ResourceRef resourceRef = resourceRefRepo.getThisEntityIfIdExist(update.getResourceRefId());
            entity.setResource(resourceRef);
        } else {
            entity.setResource(null);
        }
        SyllabusItem saved = syllabusItemRepo.save(entity);
        return syllabusItemMapper.toRes(saved);
    }

    @Override
    @Transactional
    public String delete(UUID id) {
        SyllabusItem entity = syllabusItemRepo.getThisEntityIfIdExist(id);
        syllabusItemRepo.delete(entity);
        return "Đã xóa " + syllabusItemRepo.getRepo().name() + " [" + id + "]";
    }
}