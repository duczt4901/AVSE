package com.academic_service.api.controller;

import com.academic_service.api.dto.Syllabus.SyllabusReq;
import com.academic_service.api.dto.Syllabus.SyllabusRes;
import com.academic_service.api.dto.Syllabus.SyllabusUpdateReq;
import com.academic_service.domain.service.SyllabusService;
import com.common.api.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/syllabus")
public class SyllabusController {
    private final SyllabusService syllabusService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<SyllabusRes>>> getAll() {
        List<SyllabusRes> list = syllabusService.getAll();
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(list));
    }

    @GetMapping("{courseId}")
    public ResponseEntity<ApiResponse<SyllabusRes>> getById(@PathVariable UUID courseId) {
        SyllabusRes entity = syllabusService.getById(courseId);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(entity));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<SyllabusRes>> create(@RequestBody SyllabusReq req) {
        SyllabusRes entity = syllabusService.create(req);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(entity));
    }

    @PutMapping("{courseId}")
    public ResponseEntity<ApiResponse<SyllabusRes>> update(
            @PathVariable UUID courseId,
            @RequestBody SyllabusUpdateReq req
    ) {
        SyllabusRes entity = syllabusService.update(courseId, req);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(entity));
    }

    @DeleteMapping("{courseId}")
    public ResponseEntity<ApiResponse<String>> delete(@PathVariable UUID courseId) {
        String message = syllabusService.delete(courseId);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(message));
    }
}