package com.student_service.domain.repository;

import com.common.jpa.BaseRepository;
import com.common.jpa.NamedRepository;
import com.student_service.api.dto.StudentProfile.StudentIdentity;
import com.student_service.domain.entity.StudentProfile;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Set;
import java.util.UUID;

public interface StudentProfileRepo extends BaseRepository<StudentProfile, UUID>, NamedRepository {

    @Override
    default String name(){
        return "Hồ sơ học viên";
    }

    @Override
    default String entity() {
        return "Student profile";
    }

    @Query("""
    select new com.student_service.api.dto.StudentProfile.StudentIdentity(sp.id, sp.fullName, sp.englishName)
    from StudentProfile sp
    where sp.id = :id
    """)
    StudentIdentity getIdentity(UUID id);

    @Query("""
        select sp
        from StudentProfile sp
        where sp.guardian.id = :guardianId
    """)
    Set<StudentProfile> findAllByGuardianId(@Param("guardianId") UUID guardianId);

}
