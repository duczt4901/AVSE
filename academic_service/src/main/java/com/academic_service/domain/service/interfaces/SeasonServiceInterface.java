package com.academic_service.domain.service.interfaces;

import com.academic_service.api.dto.Season.SeasonReq;
import com.academic_service.api.dto.Season.SeasonRes;
import com.academic_service.api.dto.Season.SeasonUpdateReq;

import java.util.List;

public interface SeasonServiceInterface {
    List<SeasonRes> getAll();

    SeasonRes getById(Integer id);

    SeasonRes create(SeasonReq req);

    SeasonRes update(Integer id, SeasonUpdateReq update);

    String delete(Integer id);
}