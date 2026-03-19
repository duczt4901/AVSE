package com.attendance_service.api.controller;

import com.attendance_service.api.dto.ClassSection.ClassSectionReq;
import com.attendance_service.api.dto.ClassSection.ClassSectionRes;
import com.attendance_service.domain.service.interfaces.ClassSectionServiceInterface;
import com.common.api.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/class-section")
public class ClassSectionController {

    private final ClassSectionServiceInterface classSectionService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<ClassSectionRes>>> getAll() {
        List<ClassSectionRes> res = classSectionService.getAll();
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(res));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ClassSectionRes>> getById(@PathVariable UUID id) {
        ClassSectionRes res = classSectionService.getById(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(res));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<ClassSectionRes>> create(@RequestBody @Valid ClassSectionReq req) {
        ClassSectionRes res = classSectionService.create(req);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(res));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<ClassSectionRes>> update(@PathVariable UUID id, @RequestBody @Valid ClassSectionReq req) {
        ClassSectionRes res = classSectionService.update(id, req);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(res));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> delete(@PathVariable UUID id) {
        String res = classSectionService.delete(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(res));
    }
}
