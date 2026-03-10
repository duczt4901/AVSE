package com.student_service.domain.repository;

import com.common.jpa.BaseRepository;
import com.common.jpa.NamedRepository;
import com.student_service.api.dto.Cambridge.CambridgeDetailedRes;
import com.student_service.domain.entity.Cambridge;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.UUID;

public interface CambridgeRepo extends BaseRepository<Cambridge, Integer>, NamedRepository {

    @Override
    default String name() {
        return "Cambridge";
    }

    @Override
    default String entity() {
        return "Cambridge";
    }

    List<Cambridge> findAllByStudentProfileId(UUID studentProfileId);

    @Query("""
        select new com.student_service.api.dto.Cambridge.CambridgeDetailedRes(
            c.id, c.registeredDate, c.examDate, c.shield, c.note,
            new com.student_service.api.dto.StudentProfile.StudentIdentity(
                sp.id, sp.fullName, sp.englishName
            )
        )
        from Cambridge c
        join c.studentProfile sp
    """)
    List<CambridgeDetailedRes> findAllDetailed();

}
