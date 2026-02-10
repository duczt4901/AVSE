package com.staff_service.domain.service;

import com.common.api.PageResponse;
import com.staff_service.api.dto.Staff.*;
import com.staff_service.api.mapper.StaffMapper;
import com.staff_service.domain.entity.Staff;
import com.staff_service.domain.repository.StaffRepo;
import com.staff_service.domain.repository.specs.StaffSpecifications;
import com.staff_service.domain.service.interfaces.StaffServiceInterface;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;


@RequiredArgsConstructor
@Service
public class StaffService implements StaffServiceInterface {

    private final StaffRepo staffRepo;
    private final StaffMapper staffMapper;

    @Override
    @Transactional(readOnly = true)
    public PageResponse<StaffRes> filter(StaffFilterReq filter) {
        var spec = StaffSpecifications.from(filter);
        var pageable = filter.toPageable();

        Page<Staff> page = staffRepo.findAll(spec, pageable);
        return PageResponse.map(page, staffMapper::toRes);
    }

    @Override
    public IdentityRes getIdentity(UUID id) {
        Staff entity = staffRepo.getThisEntityIfIdExist(id);
        return staffMapper.toIdentityRes(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public StaffRes getById(UUID id) {
        Staff entity = staffRepo.getThisEntityIfIdExist(id);
        return staffMapper.toRes(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public StaffDetailedRes getByIdDetailed(UUID id) {
        Staff entity = staffRepo.getThisEntityIfIdExist(id);
        return staffMapper.toDetailed(entity);
    }

    @Override
    @Transactional
    public StaffDetailedRes create(StaffReq req) {
        Staff entity = staffMapper.toModel(req);
        Staff saved  = staffRepo.save(entity);
        return staffMapper.toDetailed(saved);
    }

    @Override
    @Transactional
    public StaffDetailedRes update(UUID id, StaffUpdateReq req) {
        Staff entity = staffRepo.getThisEntityIfIdExist(id);
        staffMapper.update(entity,req);
        Staff saved = staffRepo.save(entity);
        return staffMapper.toDetailed(saved);
    }

    @Override
    @Transactional
    public String delete(UUID id) {
        Staff entity = staffRepo.getThisEntityIfIdExist(id);
        IdentityRes i = staffMapper.toIdentityRes(entity);
        staffRepo.delete(entity);
        return "Đã xóa %s [ %s # %s ]".formatted(staffRepo.getRepo().name(), i.fullName() ,i.englishName());
    }
}