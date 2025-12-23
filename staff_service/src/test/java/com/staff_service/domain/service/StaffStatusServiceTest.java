package com.staff_service.domain.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class StaffStatusServiceTest {

    @Mock
    StaffStatusRepo repo;

    @Mock
    StaffStatusMapper mapper;

    @InjectMocks
    StaffStatusService service;

    @Test
    void test_success() {
//        StaffStatusReq req = new StaffStatusReq("active", "Đang hoạt động");
//        StaffStatus mockEntity = new StaffStatus("ACTIVE", "Đang hoạt động");
//
//        when(repo.existsById("ACTIVE")).thenReturn(false);
//        when(mapper.toModel(req)).thenReturn(mockEntity);
//        when(repo.save(mockEntity)).thenReturn(mockEntity);
//        when(mapper.toDto(mockEntity)).thenReturn(new StaffStatusRes("ACTIVE", "Đang hoạt động"));
//
//        var result = service.create(req);
//
//        assertThat(result).isNotNull();
//        assertThat(result.id()).isEqualTo("ACTIVE");
//        assertThat(result.displayName()).isEqualTo("Đang hoạt động");
//
//        verify(repo).save(mockEntity);
    }
}
