package com.student_service.domain.repository;

import com.common.jpa.BaseStringIdRepository;
import com.common.jpa.NamedRepository;
import com.student_service.domain.entity.TicketType;

public interface TicketTypeRepo extends BaseStringIdRepository<TicketType>, NamedRepository {

    @Override
    default String name() {
        return "Loại phiếu bảo lưu";
    }

    @Override
    default String entity() {
        return "Ticket Type";
    }
}
