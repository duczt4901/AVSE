package com.academic_service.api.dto.Syllabus;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Builder
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class SyllabusReq {
    @NotNull(message = "{Syllabus.courseId.notBlank}")
    private String courseId;

    @NotBlank(message = "{Syllabus.title.notBlank}")
    private String title;

    @NotBlank(message = "{Syllabus.status.notBlank}")
    @Size(max = 32, message = "{Syllabus.status.size}")
    private String status;

    private String description;
}
