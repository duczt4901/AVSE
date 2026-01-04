package com.academic_service.api.dto.Room;

public record RoomRes(
    String id,
    String displayName,
    String description,
    Integer capacity,
    String status,
    String location
) { }
