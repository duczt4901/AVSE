package com.staff_service.domain.service;

import com.staff_service.api.dto.RoleActivity.*;
import com.staff_service.api.mapper.RoleActivityMapper;
import com.staff_service.domain.entity.RoleActivity;
import com.staff_service.domain.entity.embedded.RoleActivityEmbeddedId;
import com.staff_service.domain.repository.ActivityRepo;
import com.staff_service.domain.repository.RoleActivityRepo;
import com.staff_service.domain.repository.RoleRepo;
import com.staff_service.domain.service.interfaces.RoleActivityServiceInterface;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
@RequiredArgsConstructor
@Service
public class RoleActivityService implements RoleActivityServiceInterface {

    private final RoleActivityRepo roleActivityRepo;
    private final RoleActivityMapper roleActivityMapper;
    private final RoleRepo roleRepo;
    private final ActivityRepo activityRepo;

    @Override
    @Transactional(readOnly = true)
    public List<RoleActivityDetailedRes> getAll() {
        return roleActivityRepo.findAll()
                .stream()
                .map(roleActivityMapper::toDetailed)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public RoleActivityDetailedRes getByIdDetailed(String key1, String key2) {
        RoleActivityEmbeddedId id = roleActivityMapper.toId(new RoleActivityReq(key1, key2));
        RoleActivity entity = roleActivityRepo.getThisEntityIfIdExist(id);

        return roleActivityMapper.toDetailed(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public RoleActivityRes getById(String key1, String key2) {
        RoleActivityEmbeddedId id = roleActivityMapper.toId(new RoleActivityReq(key1, key2));
        RoleActivity entity = roleActivityRepo.getThisEntityIfIdExist(id);

        return roleActivityMapper.toRes(entity);
    }

    @Override
    @Transactional
    public RoleActivityRes create(RoleActivityReq req) {
        RoleActivityEmbeddedId id = roleActivityMapper.toId(req);

        roleActivityRepo.hopeThisIdDoesNotExists(id);

        RoleActivity entity = RoleActivity.of(
                roleRepo.getThisEntityIfIdExist(id.getRoleId()),
                activityRepo.getThisEntityIfIdExist(id.getActivityId()),
                id
        );

        RoleActivity saved =  roleActivityRepo.save(entity);

        return roleActivityMapper.toRes(saved);
    }

    @Override
    @Transactional
    public String delete(String key1, String key2) {
        RoleActivityEmbeddedId id = roleActivityMapper.toId(new RoleActivityReq(key1, key2));
        RoleActivity entity = roleActivityRepo.getThisEntityIfIdExist(id);
        roleActivityRepo.delete(entity);
        return "Đã xóa chức năng ["+entity.getActivity().getId()+"] cho vai trò ["+entity.getRole().getId()+"]";
    }
}