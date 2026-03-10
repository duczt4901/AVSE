package com.student_service.api.dto.Cambridge;

import com.student_service.api.dto.StudentProfile.StudentIdentity;

import java.time.LocalDate;

public record CambridgeDetailedRes (
        Integer id,
        LocalDate registeredDate,
        LocalDate examDate,
        Long shield,
        String note,
        StudentIdentity studentIdentity
) {}
