package com.student_service.api.controller;

import com.common.api.ApiResponse;
import com.student_service.api.dto.TicketType.TicketTypeReq;
import com.student_service.api.dto.TicketType.TicketTypeRes;
import com.student_service.api.dto.TicketType.TicketTypeUpdateReq;
import com.student_service.domain.service.interfaces.TicketTypeServiceInterface;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@RestController
@RequiredArgsConstructor
@RequestMapping("/ticket-type")
public class TicketTypeController {

    private final TicketTypeServiceInterface ticketTypeService;

    @GetMapping
    public ResponseEntity<ApiResponse<Set<TicketTypeRes>>> getAll() {
        Set<TicketTypeRes> res = ticketTypeService.getAll();
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(res));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<TicketTypeRes>> getById(@PathVariable String id) {
        TicketTypeRes res = ticketTypeService.getById(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(res));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<TicketTypeRes>> create(@RequestBody @Valid TicketTypeReq req) {
        TicketTypeRes res = ticketTypeService.create(req);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(res));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<TicketTypeRes>> update(
            @PathVariable String id,
            @RequestBody @Valid TicketTypeUpdateReq req
    ) {
        TicketTypeRes res = ticketTypeService.update(id, req);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(res));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> delete(@PathVariable String id) {
        String res = ticketTypeService.delete(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.success(res));
    }
}
