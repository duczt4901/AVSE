package com.staff_service.api.dto.Staff;

import com.staff_service.domain.entity.Enums.StaffStatus;

import java.time.LocalDate;
import java.util.Set;
import java.util.UUID;


public record StaffDetailedRes (
    UUID id,
    String fullName,
    String englishName,
    String email,
    LocalDate birthday,
    String phone,
    Boolean gender,
    String address,
    StaffStatus status,
    String note,
    Set<String> roles
){}

