package com.staff_service.domain.service.interfaces;

import com.staff_service.api.dto.Activity.*;

import java.util.List;

public interface ActivityServiceInterface {

    List<ActivityDetailedRes> getAll();

    ActivityDetailedRes getByIdDetailed(String id);

    ActivityRes getById(String id);

    ActivityDetailedRes create(ActivityReq req);

    ActivityDetailedRes update(String id, ActivityUpdateReq req);

    String delete(String id);

}
