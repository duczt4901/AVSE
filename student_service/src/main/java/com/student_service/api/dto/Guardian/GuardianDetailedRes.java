package com.student_service.api.dto.Guardian;

import com.student_service.api.dto.StudentProfile.StudentIdentity;

import java.util.Set;
import java.util.UUID;

public record GuardianDetailedRes (
    UUID id,
    String fullName,
    Integer phone,
    Boolean gender,
    String type,
    String note,
    Set<StudentIdentity> studentProfiles
){}
