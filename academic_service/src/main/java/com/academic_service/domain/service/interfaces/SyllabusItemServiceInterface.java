package com.academic_service.domain.service.interfaces;

import com.academic_service.api.dto.SyllabusItem.SyllabusItemReq;
import com.academic_service.api.dto.SyllabusItem.SyllabusItemRes;
import com.academic_service.api.dto.SyllabusItem.SyllabusItemUpdateReq;

import java.util.List;
import java.util.UUID;

public interface SyllabusItemServiceInterface {
    List<SyllabusItemRes> getAll();

    SyllabusItemRes getById(UUID id);

    SyllabusItemRes create(SyllabusItemReq req);

    SyllabusItemRes update(UUID id, SyllabusItemUpdateReq update);

    String delete(UUID id);
}