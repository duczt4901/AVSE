package com.student_service.api.controller;

import com.common.api.ApiResponse;
import com.student_service.domain.service.interfaces.DeferTicketServiceInterface;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/defer-ticket")
public class DeferTicketController {
    private final DeferTicketServiceInterface deferTicketService;
}
