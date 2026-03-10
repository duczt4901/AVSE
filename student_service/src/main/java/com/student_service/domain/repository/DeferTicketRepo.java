package com.student_service.domain.repository;

import com.common.jpa.BaseRepository;
import com.common.jpa.NamedRepository;
import com.student_service.domain.entity.DeferTicket;

public interface DeferTicketRepo extends BaseRepository<DeferTicket, Integer>, NamedRepository {

    @Override
    default String name() {
        return "Phiếu bảo lưu";
    }

    @Override
    default String entity(){
        return "Defer Ticket";
    }
}
