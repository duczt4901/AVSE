package com.student_service.api.controller;

import com.common.api.ApiResponse;
import com.student_service.api.dto.TermEnrollmentEvent.*;
import com.student_service.domain.service.interfaces.TermEnrollmentEventServiceInterface;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/term-enrollment-event")
public class TermEnrollmentEventController {
    private final TermEnrollmentEventServiceInterface termEnrollmentEventService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<TermEnrollmentEventRes>>> getAll() {
        List<TermEnrollmentEventRes> res = termEnrollmentEventService.getAll();
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(res));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<TermEnrollmentEventRes>> create(
            @RequestBody @Valid TermEnrollmentEventReq req) {
        TermEnrollmentEventRes res = termEnrollmentEventService.create(req);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(res));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<TermEnrollmentEventRes>> update(
            @PathVariable UUID id,
            @RequestBody @Valid TermEnrollmentEventReq req) {
        TermEnrollmentEventRes res = termEnrollmentEventService.update(req, id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(res));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> delete(@PathVariable UUID id) {
        String res = termEnrollmentEventService.delete(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.success(res));
    }

}
