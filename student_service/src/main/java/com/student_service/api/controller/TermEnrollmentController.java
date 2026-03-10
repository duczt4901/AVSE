package com.student_service.api.controller;

import com.common.api.ApiResponse;
import com.student_service.api.dto.TermEnrollment.*;
import com.student_service.domain.service.interfaces.TermEnrollmentServiceInterface;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/term-enrollment")
public class TermEnrollmentController {
    private final TermEnrollmentServiceInterface termEnrollmentService;

    @GetMapping()
    public ResponseEntity<ApiResponse<List<TermEnrollmentRes>>> getAll() {
        List<TermEnrollmentRes> res = termEnrollmentService.getAll();
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(res));
    }

    @GetMapping("/all-detail")
    public ResponseEntity<ApiResponse<List<TermEnrollmentDetailedRes>>> getAllDetailed() {
        List<TermEnrollmentDetailedRes> res = termEnrollmentService.getAllDetailed();
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(res));
    }

    @GetMapping("/students/{id}")
    public ResponseEntity<ApiResponse<List<TermEnrollmentRes>>> getAllByStudentId(
            @PathVariable UUID id) {
        List<TermEnrollmentRes> res = termEnrollmentService.getAllByStudentProfileId(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(res));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<TermEnrollmentDetailedRes>> getById(
            @PathVariable UUID id) {
        TermEnrollmentDetailedRes res = termEnrollmentService.getById(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(res));
    }

    @PostMapping()
    public ResponseEntity<ApiResponse<TermEnrollmentRes>> create(
            @RequestBody @Valid TermEnrollmentReq req) {
        TermEnrollmentRes res = termEnrollmentService.create(req);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(res));

    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<TermEnrollmentRes>> update(
            @RequestBody @Valid TermEnrollmentUpdateReq req,
            @PathVariable UUID id) {
        TermEnrollmentRes res = termEnrollmentService.update(id, req);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(res));

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> delete(
            @PathVariable UUID id){
        String res = termEnrollmentService.delete(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.success(res));
    }
}
