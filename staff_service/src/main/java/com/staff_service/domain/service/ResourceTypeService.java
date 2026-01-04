package com.staff_service.domain.service;


import com.staff_service.api.dto.ResourceType.*;
import com.staff_service.api.mapper.ResourceTypeMapper;
import com.staff_service.domain.entity.ResourceType;
import com.staff_service.domain.repository.ResourceTypeRepo;
import com.staff_service.domain.service.interfaces.ResourceTypeServiceInterface;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@RequiredArgsConstructor
@Service
public class ResourceTypeService implements ResourceTypeServiceInterface {

    private final ResourceTypeRepo resourceTypeRepo;
    private final ResourceTypeMapper resourceTypeMapper;

    @Override
    @Transactional(readOnly = true)
    public List<ResourceTypeDetailedRes> getAll() {
        return resourceTypeRepo.findAll()
                .stream()
                .map(resourceTypeMapper::toDetailed)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public ResourceTypeRes getById(String id) {
        ResourceType entity = resourceTypeRepo.getThisEntityIfIdExist(id);

        return resourceTypeMapper.toRes(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public ResourceTypeDetailedRes getByIdDetailed(String id) {
        ResourceType entity = resourceTypeRepo.getThisEntityIfIdExist(id);

        return resourceTypeMapper.toDetailed(entity);
    }

    @Override
    @Transactional
    public ResourceTypeDetailedRes create(ResourceTypeReq req) {
        resourceTypeRepo.hopeThisIdDoesNotExists(req.getId());

        ResourceType entity = resourceTypeMapper.toModel(req);
        ResourceType saved =  resourceTypeRepo.save(entity);

        return resourceTypeMapper.toDetailed(saved);
    }

    @Override
    @Transactional
    public ResourceTypeDetailedRes update(String id, ResourceTypeUpdateReq req) {
        ResourceType entity = resourceTypeRepo.getThisEntityIfIdExist(id);

        resourceTypeMapper.update(entity, req);
        ResourceType saved =  resourceTypeRepo.save(entity);

        return resourceTypeMapper.toDetailed(saved);
    }

    @Override
    @Transactional
    public String delete(String id) {
        ResourceType entity = resourceTypeRepo.getThisEntityIfIdExist(id);
        resourceTypeRepo.delete(entity);
        return "Đã xóa " + resourceTypeRepo.getRepo().name() + " [" + id + "]";
    }
}