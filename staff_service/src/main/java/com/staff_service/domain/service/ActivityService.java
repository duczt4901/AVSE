package com.staff_service.domain.service;

import com.staff_service.api.dto.Activity.*;
import com.staff_service.api.mapper.ActivityMapper;
import com.staff_service.domain.entity.Activity;
import com.staff_service.domain.repository.ActivityRepo;
import com.staff_service.domain.service.interfaces.ActivityServiceInterface;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@RequiredArgsConstructor
@Service
public class ActivityService implements ActivityServiceInterface {

    private final ActivityRepo activityRepo;
    private final ActivityMapper activityMapper;

    @Override
    @Transactional(readOnly = true)
    public List<ActivityDetailedRes> getAll() {
        return activityRepo.findAll()
                .stream()
                .map(activityMapper::toDetailed)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public ActivityRes getById(String id) {
        Activity activity = activityRepo.getThisEntityIfIdExist(id);

        return activityMapper.toRes(activity);
    }

    @Override
    @Transactional(readOnly = true)
    public ActivityDetailedRes getByIdDetailed(String id) {
        Activity activity = activityRepo.getThisEntityIfIdExist(id);
        return activityMapper.toDetailed(activity);
    }

    @Override
    @Transactional
    public ActivityDetailedRes create(ActivityReq req) {
        activityRepo.hopeThisIdDoesNotExists(req.getId());

        Activity activity = activityMapper.toModel(req);
        Activity saved =  activityRepo.save(activity);

        return activityMapper.toDetailed(saved);
    }

    @Override
    @Transactional
    public ActivityDetailedRes update(String id,ActivityUpdateReq req) {
        Activity entity = activityRepo.getThisEntityIfIdExist(id);

        activityMapper.update(entity, req);
        Activity saved =  activityRepo.save(entity);

        return activityMapper.toDetailed(saved);
    }

    @Override
    @Transactional
    public String delete(String id) {
        Activity activity = activityRepo.getThisEntityIfIdExist(id);
        activityRepo.delete(activity);
        return "Đã xóa " + activityRepo.getRepo().name() + " [" + id + "]";
    }
}
