package com.student_service.api.dto.StudentProfile;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.OffsetDateTime;
import java.util.UUID;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Builder
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class StudentProfileReq {

    @NotBlank(message = "{StudentProfile.fullName.notBlank}")
    private String fullName;

    private String englishName;

    private Boolean gender;

    @Size(max = 32, message = "{StudentProfile.sublevelId.size}")
    private String sublevelId;

    private OffsetDateTime joinedDate;

    private OffsetDateTime birthday;

    private UUID guardianId;

    private String note;

}
