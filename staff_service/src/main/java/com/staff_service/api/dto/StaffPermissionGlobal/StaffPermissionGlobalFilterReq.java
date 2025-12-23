package com.staff_service.api.dto.StaffPermissionGlobal;

import com.staff_service.api.dto.Staff.IdentityRes;
import lombok.Data;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

@Data
public class StaffPermissionGlobalFilterReq {

    private IdentityRes identity;

    private String roleId;

    private Integer page = 0;
    private Integer size = 20;
    private String sortBy = "roleId";
    private String sortDir = "DESC";

    public Pageable toPageable() {
        String sortProp;
        if(sortBy.equalsIgnoreCase("staffId")) sortProp = "identity.id";
        else sortProp = "roleId";

        Sort sort = "DESC".equalsIgnoreCase(sortDir)
                ? Sort.by(sortProp).descending()
                : Sort.by(sortProp).ascending();
        return PageRequest.of(page, size, sort);
    }
}