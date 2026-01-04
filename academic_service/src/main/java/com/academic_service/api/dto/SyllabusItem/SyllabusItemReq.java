package com.academic_service.api.dto.SyllabusItem;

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
public class SyllabusItemReq {
    @NotBlank(message = "{SyllabusItem.displayName.notBlank}")
    @Size(max = 64, message = "{SyllabusItem.displayName.size}")
    private String displayName;

    @NotNull(message = "{SyllabusItem.ordinal.notNull}")
    private Integer ordinal;

    private String objectives;

    private String description;

    @NotBlank(message = "{Syllabus.id.notBlank}")
    private String syllabusId;

    private Integer resourceRefId;
}
