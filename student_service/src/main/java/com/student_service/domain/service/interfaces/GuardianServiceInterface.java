package com.student_service.domain.service.interfaces;

import com.student_service.api.dto.Guardian.*;

import java.util.List;
import java.util.UUID;

public interface GuardianServiceInterface {

    List<GuardianRes> getAll();

    GuardianRes getById(UUID id);

    GuardianDetailedRes getByIdDetailed(UUID id);

    GuardianRes create(GuardianReq req);

    GuardianRes update(UUID id, GuardianReq req);

    String delete(UUID id);
}
