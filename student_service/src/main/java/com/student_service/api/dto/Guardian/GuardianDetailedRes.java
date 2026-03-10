package com.student_service.api.dto.Guardian;

import com.student_service.api.dto.StudentProfile.StudentIdentity;

import java.util.List;
import java.util.UUID;

public record GuardianDetailedRes (
    UUID id,
    String fullName,
    Integer phone,
    Boolean gender,
    String type,
    String note,
    List<StudentIdentity> studentProfiles
){}
