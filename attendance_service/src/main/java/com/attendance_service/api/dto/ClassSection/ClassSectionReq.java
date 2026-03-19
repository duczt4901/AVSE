package com.attendance_service.api.dto.ClassSection;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.util.UUID;

@Builder
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class ClassSectionReq {
    @NotNull(message = "{classSection.courseId.notNull}")
    private UUID courseId;

    @NotNull(message = "{classSection.subLevelId.notNull}")
    private Integer subLevelId;

    @NotNull(message = "{classSection.termId.notNull}")
    private UUID termId;

    @NotBlank(message = "{classSection.roomId.notBlank}")
    private String roomId;

    @NotBlank(message = "{classSection.classSectionStatusId.notBlank}")
    private String classSectionStatusId;

    @NotBlank(message = "{classSection.code.notBlank}")
    private String code;

    @NotBlank(message = "{classSection.name.notBlank}")
    private String name;

    private String note;
}