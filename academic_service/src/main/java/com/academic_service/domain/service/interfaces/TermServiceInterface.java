package com.academic_service.domain.service.interfaces;

import com.academic_service.api.dto.Term.TermReq;
import com.academic_service.api.dto.Term.TermRes;
import com.academic_service.api.dto.Term.TermUpdateReq;

import java.util.List;
import java.util.UUID;

public interface TermServiceInterface {
    List<TermRes> getAll();

    TermRes getById(UUID id);

    TermRes create(TermReq req);

    TermRes update(UUID id, TermUpdateReq update);

    String delete(UUID id);
}
