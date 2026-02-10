package com.student_service.domain.repository;

import com.common.jpa.BaseRepository;
import com.common.jpa.NamedRepository;
import com.student_service.domain.entity.Guardian;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.UUID;

public interface GuardianRepo extends BaseRepository<Guardian, UUID>, NamedRepository {

    @Override
    default String name() {
        return "Người giám hộ";
    }

    @Override
    default String entity(){
        return "Guardian";
    }

    @Query("""
        select distinct g
        from Guardian g
        left join fetch g.studentProfiles sp
        where g.id = :id
    """)
    Guardian findByIdDetailed(UUID id);
}
