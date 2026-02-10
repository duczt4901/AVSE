package com.staff_service.api.controller;

import com.common.api.ApiResponse;
import com.staff_service.api.dto.ResourceType.*;
import com.staff_service.domain.service.ResourceTypeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/resource-type")
public class ResourceTypeController {
    private final ResourceTypeService resourceTypeLuService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<ResourceTypeDetailedRes>>> getAll() {
        List<ResourceTypeDetailedRes> list = resourceTypeLuService.getAll();
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(list));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ResourceTypeRes>> getById(@PathVariable String id) {
        ResourceTypeRes res = resourceTypeLuService.getById(id);
        return ResponseEntity
                .status(HttpStatus.FOUND)
                .body(ApiResponse.ok(res));
    }

    @GetMapping("/{id}/detail")
    public ResponseEntity<ApiResponse<ResourceTypeDetailedRes>> getByIdDetailed(@PathVariable String id) {
        ResourceTypeDetailedRes res = resourceTypeLuService.getByIdDetailed(id);
        return ResponseEntity
                .status(HttpStatus.FOUND)
                .body(ApiResponse.ok(res));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<ResourceTypeDetailedRes>> create(@RequestBody @Valid ResourceTypeReq resourceType) {
        ResourceTypeDetailedRes res = resourceTypeLuService.create(resourceType);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.ok(res));
    }

    @PutMapping("{id}")
    public ResponseEntity<ApiResponse<ResourceTypeDetailedRes>> update(
            @PathVariable String id,
            @RequestBody @Valid ResourceTypeUpdateReq req
    ) {
        ResourceTypeDetailedRes res = resourceTypeLuService.update(id, req);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(res));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> delete(@PathVariable String id) {
        String deletedMessage = resourceTypeLuService.delete(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.success(deletedMessage));
    }
    
}
