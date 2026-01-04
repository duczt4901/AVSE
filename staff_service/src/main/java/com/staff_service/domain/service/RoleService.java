package com.staff_service.domain.service;


import com.staff_service.api.dto.Role.*;
import com.staff_service.api.dto.Staff.IdentityRes;
import com.staff_service.api.mapper.RoleMapper;
import com.staff_service.domain.entity.Role;
import com.staff_service.domain.repository.RoleRepo;
import com.staff_service.domain.service.interfaces.RoleServiceInterface;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;


@RequiredArgsConstructor
@Service
public class RoleService implements RoleServiceInterface {

    private final RoleRepo roleRepo;
    private final RoleMapper roleMapper;

    @Override
    @Transactional(readOnly = true)
    public List<RoleRes> getAll() {
        return roleRepo.findAll()
                .stream()
                .map(roleMapper::toRes)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public RoleRes getById(String id) {
        Role entity = roleRepo.getThisEntityIfIdExist(id);

        return roleMapper.toRes(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public RoleDetailedRes getByIdDetailed(String id) {
        Role entity = roleRepo.getThisEntityIfIdExist(id);

        return roleMapper.toDetailed(entity);
    }

    @Override
    @Transactional
    public RoleDetailedRes create(RoleReq req) {
        roleRepo.hopeThisIdDoesNotExists(req.getId());

        Role entity = roleMapper.toModel(req);
        Role saved =  roleRepo.save(entity);

        return roleMapper.toDetailed(saved);
    }

    @Override
    @Transactional
    public RoleDetailedRes update(String id,RoleUpdateReq req) {
        Role entity = roleRepo.getThisEntityIfIdExist(id);

        roleMapper.update(entity, req);
        entity =  roleRepo.save(entity);

        return roleMapper.toDetailed(entity);
    }

    @Override
    @Transactional
    public String delete(String id) {
        Role entity = roleRepo.getThisEntityIfIdExist(id);
        roleRepo.delete(entity);
        return "Đã xóa " + roleRepo.getRepo().name() + " [" + id + "]";
    }
}