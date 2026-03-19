package com.attendance_service.api.controller;

import com.attendance_service.api.dto.ClassSectionStatus.ClassSectionStatusReq;
import com.attendance_service.api.dto.ClassSectionStatus.ClassSectionStatusRes;
import com.attendance_service.domain.service.interfaces.ClassSectionStatusServiceInterface;
import com.common.api.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/class-section-status")
public class ClassSectionStatusController {

    private final ClassSectionStatusServiceInterface classSectionStatusService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<ClassSectionStatusRes>>> getAll() {
        List<ClassSectionStatusRes> res = classSectionStatusService.getAll();
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(res));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ClassSectionStatusRes>> getById(@PathVariable String id) {
        ClassSectionStatusRes res = classSectionStatusService.getById(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(res));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<ClassSectionStatusRes>> create(@RequestBody @Valid ClassSectionStatusReq req) {
        ClassSectionStatusRes res = classSectionStatusService.create(req);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(res));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<ClassSectionStatusRes>> update(@PathVariable String id, @RequestBody @Valid ClassSectionStatusReq req) {
        ClassSectionStatusRes res = classSectionStatusService.update(id, req);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(res));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> delete(@PathVariable String id) {
        String res = classSectionStatusService.delete(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(res));
    }
}
