package com.student_service.api.controller;

import com.common.api.ApiResponse;
import com.student_service.api.dto.TermEnrollmentStatusType.TermEnrollmentStatusTypeReq;
import com.student_service.api.dto.TermEnrollmentStatusType.TermEnrollmentStatusTypeRes;
import com.student_service.api.dto.TermEnrollmentStatusType.TermEnrollmentStatusTypeUpdateReq;
import com.student_service.domain.service.interfaces.TermEnrollmentStatusTypeServiceInterface;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@RestController
@RequiredArgsConstructor
@RequestMapping("/term-enrollment-status-type")
public class TermEnrollmentStatusTypeController {

    private final TermEnrollmentStatusTypeServiceInterface termEnrollmentStatusTypeService;

    @GetMapping
    public ResponseEntity<ApiResponse<Set<TermEnrollmentStatusTypeRes>>> getAll() {
        Set<TermEnrollmentStatusTypeRes> res = termEnrollmentStatusTypeService.getAll();
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(res));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<TermEnrollmentStatusTypeRes>> getById(@PathVariable String id) {
        TermEnrollmentStatusTypeRes res = termEnrollmentStatusTypeService.getById(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(res));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<TermEnrollmentStatusTypeRes>> create(
            @RequestBody @Valid TermEnrollmentStatusTypeReq req
    ) {
        TermEnrollmentStatusTypeRes res = termEnrollmentStatusTypeService.create(req);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(res));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<TermEnrollmentStatusTypeRes>> update(
            @PathVariable String id,
            @RequestBody @Valid TermEnrollmentStatusTypeUpdateReq req
    ) {
        TermEnrollmentStatusTypeRes res = termEnrollmentStatusTypeService.update(id, req);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(res));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> delete(@PathVariable String id) {
        String res = termEnrollmentStatusTypeService.delete(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.success(res));
    }
}
