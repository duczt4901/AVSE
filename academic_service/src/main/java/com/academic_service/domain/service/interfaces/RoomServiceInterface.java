package com.academic_service.domain.service.interfaces;

import com.academic_service.api.dto.Room.*;

import java.util.List;

public interface RoomServiceInterface {
    List<RoomRes> getAll();

    RoomRes getById(String id);

    RoomRes create(RoomReq req);

    RoomRes update(String id, RoomUpdateReq update);

    String delete(String id);
}