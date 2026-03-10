package com.student_service.domain.service.interfaces;

import com.student_service.api.dto.DeferTicket.DeferTicketReq;
import com.student_service.api.dto.DeferTicket.DeferTicketRes;
import com.student_service.api.dto.DeferTicket.DeferTicketUpdateReq;

import java.util.List;
import java.util.UUID;

public interface DeferTicketServiceInterface {

    List<DeferTicketRes> getAll();

    DeferTicketRes getById(Integer id);

    DeferTicketRes create(DeferTicketReq req);

    DeferTicketRes update(Integer id, DeferTicketUpdateReq req);

    String delete(Integer id);

}
