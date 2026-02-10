package com.student_service.domain.service.interfaces;

import com.student_service.api.dto.Cambridge.*;

import java.util.List;

public interface CambridgeServiceInterface {

    List<CambridgeRes> getAll();

    CambridgeRes getById(Long id);

    List<CambridgeDetailedRes> getAllDetailed();

    CambridgeDetailedRes getByIdDetailed(Long id);

    CambridgeRes create(CambridgeReq req);

    CambridgeRes update(Long id, CambridgeUpdateReq req);

    String delete(Long id);

}
