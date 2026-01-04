package com.staff_service.domain.repository;

import com.common.jpa.BaseRepository;
import com.common.jpa.NamedRepository;
import com.staff_service.api.dto.Staff.IdentityRes;
import com.staff_service.domain.entity.Staff;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.UUID;

public interface StaffRepo extends BaseRepository<Staff, UUID>, NamedRepository, JpaSpecificationExecutor<Staff> {

    @Override
    default String name() {
        return "Nhân sự";
    }

    @Override
    default String entity(){return "Staff";}

    default IdentityRes getThisStaffIdentity(UUID id) {
        Staff e = getThisEntityIfIdExist(id);
        return new IdentityRes(e.getId(), e.getFullName(), e.getEnglishName());
    }

}
