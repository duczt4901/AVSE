package com.student_service.domain.service.interfaces;

import com.student_service.api.dto.Cambridge.*;

import java.util.List;

public interface CambridgeServiceInterface {

    List<CambridgeRes> getAll();

    CambridgeRes getById(Integer id);

    List<CambridgeDetailedRes> getAllDetailed();

    CambridgeDetailedRes getByIdDetailed(Integer id);

    CambridgeRes create(CambridgeReq req);

    CambridgeRes update(Integer id, CambridgeUpdateReq req);

    String delete(Integer id);

}
