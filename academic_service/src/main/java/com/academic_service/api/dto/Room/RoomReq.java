package com.academic_service.api.dto.Room;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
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
    @Size(max = 32, message = "{Room.id.size}")
    private String id;

    @NotBlank(message = "{Room.displayName.notBlank}")
    @Size(max = 64, message = "{Room.displayName.size}")
    private String displayName;

    private String description;

    private Integer capacity;

    private String status;

    private String location;
}
