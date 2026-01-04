package com.academic_service.domain.service.interfaces;

import com.academic_service.api.dto.Period.PeriodReq;
import com.academic_service.api.dto.Period.PeriodRes;
import com.academic_service.api.dto.Period.PeriodUpdateReq;

import java.util.List;

public interface PeriodServiceInterface {
    List<PeriodRes> getAll();

    PeriodRes getById(String id);

    PeriodRes create(PeriodReq req);

    PeriodRes update(String id, PeriodUpdateReq update);

    String delete(String id);
}