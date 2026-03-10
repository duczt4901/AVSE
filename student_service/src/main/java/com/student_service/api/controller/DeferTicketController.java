package com.student_service.api.controller;

import com.common.api.ApiResponse;
import com.student_service.api.dto.DeferTicket.DeferTicketReq;
import com.student_service.api.dto.DeferTicket.DeferTicketRes;
import com.student_service.api.dto.DeferTicket.DeferTicketUpdateReq;
import com.student_service.domain.entity.DeferTicket;
import com.student_service.domain.service.interfaces.DeferTicketServiceInterface;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/defer-ticket")
public class DeferTicketController {
    private final DeferTicketServiceInterface deferTicketService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<DeferTicketRes>>> getAll() {
        List<DeferTicketRes> res = deferTicketService.getAll();
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(res));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<DeferTicketRes>> getById(@PathVariable Long id) {
        DeferTicketRes res = deferTicketService.getById(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(res));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<DeferTicketRes>> create(@RequestBody @Valid DeferTicketReq req) {
        DeferTicketRes res = deferTicketService.create(req);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(res));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<DeferTicketRes>> update(
            @PathVariable @Valid Long id,
            @RequestBody DeferTicketUpdateReq req) {
        DeferTicketRes res = deferTicketService.update(id, req);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(res));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> delete(@PathVariable Long id) {
        String res = deferTicketService.delete(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.success(res));
    }
}
