package com.academic_service.domain.service.interfaces;

import com.academic_service.api.dto.Level.LevelReq;
import com.academic_service.api.dto.Level.LevelRes;
import com.academic_service.api.dto.Level.LevelUpdateReq;

import java.util.List;

public interface LevelServiceInterface {
    List<LevelRes> getAll();

    LevelRes getById(String id);

    LevelRes create(LevelReq req);

    LevelRes update(String id, LevelUpdateReq update);

    String delete(String id);
}