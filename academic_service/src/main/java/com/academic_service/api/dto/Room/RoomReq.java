package com.academic_service.api.dto.Room;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Builder
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class RoomReq {
    @NotBlank(message = "{Room.id.notBlank}")
    private String id;

    private String description;

    private Integer capacity;

    private String status;

    private String location;
}
