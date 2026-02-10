package com.student_service.domain.service.interfaces;

import com.student_service.api.dto.TicketType.*;

import java.util.Set;

public interface TicketTypeServiceInterface {
    Set<TicketTypeRes> getAll();
    TicketTypeRes getById(String id);
    TicketTypeRes create(TicketTypeReq req);
    TicketTypeRes update(String id, TicketTypeUpdateReq req);
    String delete(String id);
}
