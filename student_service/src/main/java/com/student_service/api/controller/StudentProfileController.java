package com.student_service.api.controller;

import com.common.api.ApiResponse;
import com.student_service.api.dto.StudentProfile.StudentIdentity;
import com.student_service.api.dto.StudentProfile.StudentProfileReq;
import com.student_service.api.dto.StudentProfile.StudentProfileRes;
import com.student_service.domain.service.interfaces.StudentProfileServiceInterface;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Set;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/student-profile")
public class StudentProfileController {

    private final StudentProfileServiceInterface studentProfileService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<StudentProfileRes>>> getAll() {
        List<StudentProfileRes> res = studentProfileService.getAll();
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(res));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<StudentProfileRes>> getById(@PathVariable UUID id) {
        StudentProfileRes res = studentProfileService.getById(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(res));
    }

    @GetMapping("/{id}/identity")
    public ResponseEntity<ApiResponse<StudentIdentity>> getByIdIdentity(@PathVariable UUID id) {
        StudentIdentity res = studentProfileService.getByIdIdentity(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(res));
    }

    @GetMapping("/guardian/{guardianId}")
    public ResponseEntity<ApiResponse<List<StudentProfileRes>>> getAllByGuardianId(@PathVariable UUID guardianId) {
        List<StudentProfileRes> res = studentProfileService.getAllByGuardianId(guardianId);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(res));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<StudentProfileRes>> create(@RequestBody @Valid StudentProfileReq req) {
        StudentProfileRes res = studentProfileService.create(req);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(res));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<StudentProfileRes>> update(
            @PathVariable UUID id,
            @RequestBody @Valid StudentProfileReq req
    ) {
        StudentProfileRes res = studentProfileService.update(id, req);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(res));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> delete(@PathVariable UUID id) {
        String res = studentProfileService.delete(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.success(res));
    }
}
