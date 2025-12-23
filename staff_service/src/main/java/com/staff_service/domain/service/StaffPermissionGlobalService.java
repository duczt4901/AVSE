package com.staff_service.domain.service;

import com.common.api.PageResponse;
import com.staff_service.api.dto.Role.RoleRes;
import com.staff_service.api.dto.Staff.IdentityRes;
import com.staff_service.api.dto.StaffPermissionGlobal.*;
import com.staff_service.api.mapper.RoleMapper;
import com.staff_service.api.mapper.StaffMapper;
import com.staff_service.api.mapper.StaffPermissionGlobalMapper;
import com.staff_service.domain.entity.Role;
import com.staff_service.domain.entity.StaffPermissionGlobal;
import com.staff_service.domain.entity.embedded.StaffPermissionGlobalEmbeddedId;
import com.staff_service.domain.repository.RoleRepo;
import com.staff_service.domain.repository.StaffPermissionGlobalRepo;
import com.staff_service.domain.repository.StaffRepo;
import com.staff_service.domain.repository.specs.StaffPermissionGlobalSpecifications;
import com.staff_service.domain.service.interfaces.StaffPermissionGlobalServiceInterface;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

@RequiredArgsConstructor
@Service
public class StaffPermissionGlobalService implements StaffPermissionGlobalServiceInterface {

    private final StaffPermissionGlobalRepo staffPermissionGlobalRepo;
    private final StaffPermissionGlobalMapper staffPermissionGlobalMapper;
    private final RoleMapper roleMapper;
    private final RoleRepo roleRepo;
    private final StaffRepo staffRepo;
    private final StaffMapper staffMapper;

    @Override
    @Transactional(readOnly = true)
    public List<StaffPermissionGlobalDetailedByStaffRes> getAllRoleOfStaffs() {

        List<StaffPermissionGlobal> rows = staffPermissionGlobalRepo.findAllWithStaffAndRole();
        Map<UUID, StaffPermissionGlobalDetailedByStaffRes> result = new HashMap<>();

        for (var row : rows) {
            UUID staffId = row.getStaff().getId();

            // Nếu staff chưa có trong map → thêm mới
            result.computeIfAbsent(staffId, id ->
                    new StaffPermissionGlobalDetailedByStaffRes(
                            staffMapper.toIdentityRes(row.getStaff()),
                            new HashSet<>()
                    )
            );

            // Thêm role vào set
            StaffPermissionGlobalDetailedByStaffRes res = result.get(staffId);
            res.roles().add(roleMapper.toRes(row.getRole()));
        }

        return new ArrayList<>(result.values());
    }


    @Override
    @Transactional(readOnly = true)
    public List<StaffPermissionGlobalDetailedByRoleRes> getAllStaffOfRoles() {

        List<StaffPermissionGlobal> rows = staffPermissionGlobalRepo.findAllWithStaffAndRole();
        Map<String, StaffPermissionGlobalDetailedByRoleRes> result = new HashMap<>();

        for (var row : rows) {
            String roleId = row.getRole().getId();

            // Nếu role chưa có trong map → thêm mới
            result.computeIfAbsent(roleId, id ->
                    new StaffPermissionGlobalDetailedByRoleRes(
                            roleMapper.toRes(roleRepo.getThisEntityIfIdExist(roleId)),
                            new HashSet<>()
                    )
            );

            // Thêm staff vào set
            StaffPermissionGlobalDetailedByRoleRes res = result.get(roleId);
            res.identities().add(staffMapper.toIdentityRes(row.getStaff()));
        }
        return new ArrayList<>(result.values());
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponse<StaffPermissionGlobalDetailedRes> filter(StaffPermissionGlobalFilterReq filter) {
        var spec     = StaffPermissionGlobalSpecifications.from(filter);
        var pageable = filter.toPageable();

        Page<StaffPermissionGlobal> page = staffPermissionGlobalRepo.findAll(spec, pageable);
        return PageResponse.map(page, entity
                ->  staffPermissionGlobalMapper.toDetailed(
                    roleMapper.toRes(roleRepo.getThisEntityIfIdExist(entity.getRole().getId())),
                    staffRepo.getThisStaffIdentity(entity.getStaff().getId())
            ));
    }

    @Override
    @Transactional(readOnly = true)
    public List<StaffPermissionGlobalDetailedRes> getAll() {
        return staffPermissionGlobalRepo.findAll()
                .stream()
                .map(entity
                    ->  staffPermissionGlobalMapper.toDetailed(
                            roleMapper.toRes(roleRepo.getThisEntityIfIdExist(entity.getRole().getId())),
                            staffRepo.getThisStaffIdentity(entity.getStaff().getId())
                        ))
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public StaffPermissionGlobalDetailedRes getByIdDetailed(String key1, UUID key2) {
        staffPermissionGlobalRepo.getThisEntityIfIdExist(
                staffPermissionGlobalMapper.toId(key1, key2)
        );

        return staffPermissionGlobalMapper.toDetailed(
                roleMapper.toRes(roleRepo.getThisEntityIfIdExist(key1)),
                staffRepo.getThisStaffIdentity(key2)
        );
    }

    @Override
    @Transactional(readOnly = true)
    public StaffPermissionGlobalRes getById(String key1, UUID key2) {
        StaffPermissionGlobalEmbeddedId id = staffPermissionGlobalMapper.toId(key1, key2);
        StaffPermissionGlobal entity = staffPermissionGlobalRepo.getThisEntityIfIdExist(id);

        return staffPermissionGlobalMapper.toRes(entity);
    }

    @Override
    @Transactional
    public StaffPermissionGlobalDetailedRes create(StaffPermissionGlobalReq req) {
        StaffPermissionGlobalEmbeddedId id = staffPermissionGlobalMapper.toId(req.getRoleId(), req.getStaffId());
        staffPermissionGlobalRepo.hopeThisIdDoesNotExists(id);
        StaffPermissionGlobal entity = StaffPermissionGlobal
                .builder()
                .id(id)
                .role(roleRepo.getThisEntityIfIdExist(id.getRoleId()))
                .staff(staffRepo.getThisEntityIfIdExist(id.getStaffId()))
                .build();
        StaffPermissionGlobal saved =  staffPermissionGlobalRepo.save(entity);
        return staffPermissionGlobalMapper.toDetailed(
                roleMapper.toRes(roleRepo.getThisEntityIfIdExist(saved.getRole().getId())),
                staffRepo.getThisStaffIdentity(saved.getStaff().getId())
        );
    }

    @Override
    @Transactional
    public String delete(String key1, UUID key2) {
        StaffPermissionGlobalEmbeddedId id =
            staffPermissionGlobalMapper.toId(key1, key2);
        StaffPermissionGlobal entity = staffPermissionGlobalRepo.getThisEntityIfIdExist(id);
        IdentityRes i = staffRepo.getThisStaffIdentity(entity.getStaff().getId());
        String message = "["+ i.fullName() + " # " + i.englishName() + "] đã mất chức [" + entity.getRole().getDisplayName() + "]";
        staffPermissionGlobalRepo.delete(entity);
        return message;
    }
}
