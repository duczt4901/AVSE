package com.staff_service.api.dto.Staff;

import com.staff_service.domain.entity.Enums.StaffStatus;
import lombok.Data;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
import java.util.List;

@Data
public class StaffFilterReq {

    private String fullName;

    private StaffStatus status;

    private String keyword;

    private List<String> roleIds;

    private Boolean active;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate joinedFrom;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate joinedTo;

    private Integer page = 0;
    private Integer size = 20;
    private String sortBy = "fullName";
    private String sortDir = "DESC";

    public Pageable toPageable() {
        String sortProp = switch (sortBy) {
            case "fullName"     -> "fullName";
            case "statusCode"   -> "status.code";
            case "roleId"       -> "globalPermissions.id.roleId";
            default             -> "fullName";
        };

        Sort sort = "DESC".equalsIgnoreCase(sortDir)
                ? Sort.by(sortProp).descending()
                : Sort.by(sortProp).ascending();
        return PageRequest.of(page, size, sort);
    }
}
