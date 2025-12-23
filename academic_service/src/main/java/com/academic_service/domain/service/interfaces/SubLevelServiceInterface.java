package com.academic_service.domain.service.interfaces;

import com.academic_service.api.dto.SubLevel.SubLevelReq;
import com.academic_service.api.dto.SubLevel.SubLevelRes;
import com.academic_service.api.dto.SubLevel.SubLevelUpdateReq;

import java.util.List;

public interface SubLevelServiceInterface {

    List<SubLevelRes> getAll();

    SubLevelRes getById(String id);

    SubLevelRes create(SubLevelReq req);

    SubLevelRes update(String id, SubLevelUpdateReq update);

    String delete(String id);
}
