package com.staff_service.domain.service;

import com.staff_service.api.dto.Staff.IdentityRes;
import com.staff_service.api.dto.StaffPermissionBinding.*;
import com.staff_service.api.mapper.StaffMapper;
import com.staff_service.api.mapper.StaffPermissionBindingMapper;
import com.staff_service.domain.entity.ResourceType;
import com.staff_service.domain.entity.Role;
import com.staff_service.domain.entity.Staff;
import com.staff_service.domain.entity.StaffPermissionBinding;
import com.staff_service.domain.repository.*;
import com.staff_service.domain.service.interfaces.StaffPermissionBindingServiceInterface;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class StaffPermissionBindingService implements StaffPermissionBindingServiceInterface {

    private final StaffPermissionBindingRepo spbRepo;
    private final StaffPermissionBindingMapper spbMapper;
    private final StaffRepo staffRepo;
    private final RoleRepo roleRepo;
    private final ResourceTypeRepo resourceTypeRepo;

    @Override
    @Transactional(readOnly = true)
    public StaffPermissionBindingRes getById(UUID id) {
        StaffPermissionBinding entity = spbRepo.getThisEntityIfIdExist(id);
        return spbMapper.toRes(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public StaffPermissionBindingDetailedRes getByIdDetailed(UUID id) {
        StaffPermissionBinding entity = spbRepo.getThisEntityIfIdExist(id);
        IdentityRes i = staffRepo.getThisStaffIdentity(entity.getStaff().getId());
        return spbMapper.toDetailed(entity, i);
    }

    @Override
    @Transactional(readOnly = true)
    public List<StaffPermissionBindingRes> getAll() {
        return spbRepo.findAll()
                .stream()
                .map(spbMapper::toRes)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<StaffPermissionBindingDetailedRes> getAllDetailed() {
        return spbRepo.findAll()
                .stream()
                .map(entity -> {
                    IdentityRes i = staffRepo.getThisStaffIdentity(entity.getStaff().getId());
                    return spbMapper.toDetailed(entity, i);
                })
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public BindingOfAStaffRes findAllByStaffId(UUID id) {
        Staff entity = staffRepo.getThisEntityIfIdExist(id);
        IdentityRes i = staffRepo.getThisStaffIdentity(entity.getId());
        return spbMapper.toBindingOfAStaffRes(i,spbRepo.findAllByStaffId(id)
                .stream()
                .map(spbMapper::toRes)
                .toList());
    }

    @Override
    @Transactional
    public StaffPermissionBindingDetailedRes create(StaffPermissionBindingReq req) {
        StaffPermissionBinding entity = toModelUniqueExistenceCheck(req);
        StaffPermissionBinding saved = spbRepo.save(entity);
        IdentityRes i = staffRepo.getThisStaffIdentity(saved.getStaff().getId());
        return spbMapper.toDetailed(saved, i);
    }

    @Override
    @Transactional
    public StaffPermissionBindingDetailedRes update(UUID id,StaffPermissionBindingReq req) {
        StaffPermissionBinding e = spbRepo.getThisEntityIfIdExist(id);
        toModelUniqueExistenceCheck(req);
        spbMapper.update(e, req);
        StaffPermissionBinding updated = spbRepo.save(e);
        IdentityRes i = staffRepo.getThisStaffIdentity(updated.getStaff().getId());
        return spbMapper.toDetailed(updated, i);
    }

    @Override
    @Transactional
    public String delete(UUID id){
        StaffPermissionBinding entity = spbRepo.getThisEntityIfIdExist(id);
        IdentityRes i = staffRepo.getThisStaffIdentity(entity.getStaff().getId());
        spbRepo.delete(entity);
        return "Đã xóa phân quyền của "
                + i.fullName()
                + " # "
                + i.englishName()
                + " đối với "
                + entity.getResourceType().getDisplayName()
                + " "
                + entity.getResourceIndexing();
    }

    private StaffPermissionBinding toModelUniqueExistenceCheck(StaffPermissionBindingReq req) {
        Staff staff = staffRepo.getThisEntityIfIdExist(req.getStaffId());
        Role role = roleRepo.getThisEntityIfIdExist(req.getRoleId());
        ResourceType resourceType = resourceTypeRepo.getThisEntityIfIdExist(req.getResourceTypeId());
        IdentityRes i = staffRepo.getThisStaffIdentity(staff.getId());
        spbRepo.uniqueCheck(
                i,
                role.getId(),
                resourceType.getId(),
                req.getResourceIndexing()
        );

        return spbMapper.toModel(req, staff, role, resourceType);
    }

}


