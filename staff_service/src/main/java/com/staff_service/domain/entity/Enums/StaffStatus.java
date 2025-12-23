package com.staff_service.domain.entity.Enums;

import com.common.error.BadRequestException;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum StaffStatus {
    ACTIVE          ("ACTIVE", "Hoạt động"),
    INACTIVE        ("INACTIVE", "Ngừng hoạt động"),
    PROBATION       ("PROBATION", "Thử việc");

    private final String code;
    private final String displayName;

    public static StaffStatus fromCode(String code) {
        for (var s : values()) {
            if (s.code.equalsIgnoreCase(code)) return s;
        }
        throw new BadRequestException("Mã trạng thái nhân viên không tồn tại");
    }

    public static StaffStatus safeFromCode(String code) {
        if (code == null || code.isBlank()) return ACTIVE;

        return fromCode(code);
    }

}
