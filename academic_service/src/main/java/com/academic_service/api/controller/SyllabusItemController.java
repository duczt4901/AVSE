package com.academic_service.api.controller;

import com.academic_service.api.dto.SyllabusItem.SyllabusItemReq;
import com.academic_service.api.dto.SyllabusItem.SyllabusItemRes;
import com.academic_service.api.dto.SyllabusItem.SyllabusItemUpdateReq;
import com.academic_service.domain.service.SyllabusItemService;
import com.common.api.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/syllabus-item")
public class SyllabusItemController {
    private final SyllabusItemService syllabusItemService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<SyllabusItemRes>>> getAll() {
        List<SyllabusItemRes> list = syllabusItemService.getAll();
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(list));
    }

    @GetMapping("{id}")
    public ResponseEntity<ApiResponse<SyllabusItemRes>> getById(@PathVariable UUID id) {
        SyllabusItemRes entity = syllabusItemService.getById(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(entity));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<SyllabusItemRes>> create(@RequestBody SyllabusItemReq req) {
        SyllabusItemRes entity = syllabusItemService.create(req);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(entity));
    }

    @PutMapping("{id}")
    public ResponseEntity<ApiResponse<SyllabusItemRes>> update(
            @PathVariable UUID id,
            @RequestBody SyllabusItemUpdateReq req
    ) {
        SyllabusItemRes entity = syllabusItemService.update(id, req);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(entity));
    }

    @DeleteMapping("{id}")
    public ResponseEntity<ApiResponse<String>> delete(@PathVariable UUID id) {
        String message = syllabusItemService.delete(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(message));
    }
}