package com.student_service.domain.service.interfaces;

import com.common.kafkaDto.StaffIdentity.StaffIdentityReply;
import com.common.restDto.staff.StaffIdentityRes;
import com.student_service.api.dto.DeferTicket.DeferTicketReq;
import com.student_service.api.dto.DeferTicket.DeferTicketRes;
import com.student_service.api.dto.DeferTicket.DeferTicketUpdateReq;

import java.util.Optional;
import java.util.Set;
import java.util.UUID;

public interface DeferTicketServiceInterface {

    Set<DeferTicketRes> getAll();

/*    DeferTicketRes getById(Long id);*/

    Optional<StaffIdentityRes> getById(UUID staffId);

    DeferTicketRes create(DeferTicketReq req);

    DeferTicketRes update(Long id, DeferTicketUpdateReq req);

    String delete(Long id);

}
