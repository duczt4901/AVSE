package com.student_service.domain.service;

import com.common.kafkaDto.StaffIdentity.StaffIdentityReply;
import com.common.restDto.staff.StaffIdentityClient;
import com.common.restDto.staff.StaffIdentityRes;
import com.student_service.api.dto.DeferTicket.DeferTicketReq;
import com.student_service.api.dto.DeferTicket.DeferTicketRes;
import com.student_service.api.dto.DeferTicket.DeferTicketUpdateReq;
import com.student_service.api.kafka.StaffExistsClient;
import com.student_service.api.kafka.StaffGetIdentityClient;
import com.student_service.domain.repository.DeferTicketRepo;
import com.student_service.domain.repository.TermEnrollmentRepo;
import com.student_service.domain.repository.TicketTypeRepo;
import com.student_service.domain.service.interfaces.DeferTicketServiceInterface;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class DeferTicketService implements DeferTicketServiceInterface {

    private final DeferTicketRepo deferTicketRepo;
    private final TermEnrollmentRepo termEnrollmentRepo;
    private final TicketTypeRepo ticketTypeRepo;

    private final StaffExistsClient staffExistsClient;
    private final StaffGetIdentityClient staffGetIdentityClient;
    private final StaffIdentityClient staffIdentityClient;

    private static final Duration STAFF_TIMEOUT = Duration.ofSeconds(3);

    @Override
    public Set<DeferTicketRes> getAll() {
        return Set.of();
    }

    @Override
    public Optional<StaffIdentityRes> getById(UUID id) {
        Optional<StaffIdentityRes> identityOpt;
        try {
            identityOpt = staffIdentityClient.getIdentity(id); // vì TimeLimiter đã giới hạn 300ms
        } catch (Exception e) {
            identityOpt = Optional.empty();
        }
        return identityOpt;
    }

    @Override
    public DeferTicketRes create(DeferTicketReq req) {
        return null;
    }

    @Override
    public DeferTicketRes update(Long id, DeferTicketUpdateReq req) {
        return null;
    }

    @Override
    public String delete(Long id) {
        return "";
    }

}
