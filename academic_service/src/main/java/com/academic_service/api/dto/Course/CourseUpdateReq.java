package com.academic_service.api.dto.Course;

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
public class CourseUpdateReq {
    @NotBlank(message = "{Course.displayName.notBlank}")
    @Size(min = 3, max = 32, message = "{Course.displayName.size}")
    private String displayName;

    @NotNull(message = "{Course.price.notBlank}")
    private Integer price;

    @NotNull(message = "{Course.price.notBlank}")
    private Integer targetSessionCount;

    @NotBlank(message = "{Course.learningType.notBlank}")
    @Size(max = 32, message = "{Course.learningType.size}")
    private String learningType;

    @NotBlank(message = "{SubLevel.id.notBlank}")
    @Size(max = 32, message = "{SubLevel.id.size}")
    private String subLevel;
}
