package com.student_service.api.controller;

import com.common.api.ApiResponse;
import com.common.kafkaDto.StaffIdentity.StaffIdentityReply;
import com.common.restDto.staff.StaffIdentityRes;
import com.student_service.domain.service.interfaces.DeferTicketServiceInterface;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/defer-ticket")
public class DeferTicketController {
    private final DeferTicketServiceInterface deferTicketService;

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Optional<StaffIdentityRes>>> getById(@PathVariable UUID id) {
        Optional<StaffIdentityRes> res = deferTicketService.getById(id);
        return ResponseEntity
                .status(HttpStatus.FOUND)
                .body(ApiResponse.ok(res));
    }
}
