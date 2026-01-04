package com.academic_service.api.controller;

import com.academic_service.api.dto.Level.*;
import com.academic_service.domain.service.LevelService;
import com.common.api.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/level")
public class LevelController {
    private final LevelService levelService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<LevelRes>>> getAll() {
        List<LevelRes> list = levelService.getAll();
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(list));
    }

    @GetMapping("{id}")
    public ResponseEntity<ApiResponse<LevelRes>> getById(@PathVariable String id) {
        LevelRes entity = levelService.getById(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(entity));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<LevelRes>> create(@RequestBody @Valid LevelReq req) {
        LevelRes entity = levelService.create(req);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(entity));
    }

    @PutMapping("{id}")
    public ResponseEntity<ApiResponse<LevelRes>> update(
            @PathVariable String id,
            @RequestBody @Valid LevelUpdateReq req
    ) {
        LevelRes entity = levelService.update(id, req);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(entity));
    }

    @DeleteMapping("{id}")
    public ResponseEntity<ApiResponse<String>> delete(@PathVariable String id) {
        String message = levelService.delete(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(message));
    }
}