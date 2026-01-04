package com.academic_service.domain.service;

import com.academic_service.api.dto.ResouceRef.ResourceRefReq;
import com.academic_service.api.dto.ResouceRef.ResourceRefRes;
import com.academic_service.api.dto.ResouceRef.ResourceRefUpdateReq;
import com.academic_service.api.mapper.ResourceRefMapper;
import com.academic_service.domain.entity.ResourceRef;
import com.academic_service.domain.repository.ResourceRefRepo;
import com.academic_service.domain.service.interfaces.ResourceRefServiceInterface;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@RequiredArgsConstructor
@Service
public class ResourceRefService implements ResourceRefServiceInterface {

    private final ResourceRefRepo resourceRefRepo;
    private final ResourceRefMapper resourceRefMapper;

    @Override
    @Transactional(readOnly = true)
    public List<ResourceRefRes> getAll() {
        return resourceRefRepo.findAll()
                .stream()
                .map(resourceRefMapper::toRes)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public ResourceRefRes getById(Integer id) {
        ResourceRef entity = resourceRefRepo.getThisEntityIfIdExist(id);
        return resourceRefMapper.toRes(entity);
    }

    @Override
    @Transactional
    public ResourceRefRes create(ResourceRefReq req) {
        ResourceRef entity = resourceRefMapper.toModel(req);
        ResourceRef saved = resourceRefRepo.save(entity);
        return resourceRefMapper.toRes(saved);
    }

    @Override
    @Transactional
    public ResourceRefRes update(Integer id, ResourceRefUpdateReq update) {
        ResourceRef entity = resourceRefRepo.getThisEntityIfIdExist(id);
        resourceRefMapper.update(entity, update);
        ResourceRef saved = resourceRefRepo.save(entity);
        return resourceRefMapper.toRes(saved);
    }

    @Override
    @Transactional
    public String delete(Integer id) {
        ResourceRef entity = resourceRefRepo.getThisEntityIfIdExist(id);
        resourceRefRepo.delete(entity);
        return "Đã xóa " + resourceRefRepo.getRepo().name() + " [" + id + "]";
    }
}