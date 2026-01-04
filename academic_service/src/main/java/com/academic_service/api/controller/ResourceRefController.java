package com.academic_service.api.controller;

import com.academic_service.api.dto.ResouceRef.ResourceRefReq;
import com.academic_service.api.dto.ResouceRef.ResourceRefRes;
import com.academic_service.api.dto.ResouceRef.ResourceRefUpdateReq;
import com.academic_service.domain.service.ResourceRefService;
import com.common.api.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/resource-ref")
public class ResourceRefController {
    private final ResourceRefService resourceRefService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<ResourceRefRes>>> getAll() {
        List<ResourceRefRes> list = resourceRefService.getAll();
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(list));
    }

    @GetMapping("{id}")
    public ResponseEntity<ApiResponse<ResourceRefRes>> getById(@PathVariable Integer id) {
        ResourceRefRes entity = resourceRefService.getById(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(entity));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<ResourceRefRes>> create(@RequestBody ResourceRefReq req) {
        ResourceRefRes entity = resourceRefService.create(req);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(entity));
    }

    @PutMapping("{id}")
    public ResponseEntity<ApiResponse<ResourceRefRes>> update(
            @PathVariable Integer id,
            @RequestBody ResourceRefUpdateReq req
    ) {
        ResourceRefRes entity = resourceRefService.update(id, req);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(entity));
    }

    @DeleteMapping("{id}")
    public ResponseEntity<ApiResponse<String>> delete(@PathVariable Integer id) {
        String message = resourceRefService.delete(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(message));
    }
}