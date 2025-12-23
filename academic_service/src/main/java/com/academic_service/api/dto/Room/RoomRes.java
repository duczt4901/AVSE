package com.academic_service.api.dto.Room;

public record RoomRes(
    String id,
    String description,
    Integer capacity,
    String status,
    String location
) { }
