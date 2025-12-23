package com.academic_service.domain.repository;

import com.academic_service.domain.entity.Room;
import com.common.jpa.BaseStringIdRepository;
import com.common.jpa.NamedRepository;

public interface RoomRepo extends BaseStringIdRepository<Room>, NamedRepository {
    @Override
    default String entityName(){return "Phòng học";}
}
