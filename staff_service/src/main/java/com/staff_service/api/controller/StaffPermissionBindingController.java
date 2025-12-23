package com.staff_service.api.controller;

import com.common.api.ApiResponse;
import com.staff_service.api.dto.StaffPermissionBinding.StaffPermissionBindingDetailedRes;
import com.staff_service.api.dto.StaffPermissionBinding.StaffPermissionBindingReq;
import com.staff_service.api.dto.StaffPermissionBinding.StaffPermissionBindingRes;
import com.staff_service.domain.service.StaffPermissionBindingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/staff-permission-binding")
public class StaffPermissionBindingController {
    private final StaffPermissionBindingService spbService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<StaffPermissionBindingRes>>> getAll() {
        List<StaffPermissionBindingRes> list = spbService.getAll();
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(list));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<StaffPermissionBindingRes>> getById(@PathVariable UUID id) {
        StaffPermissionBindingRes res = spbService.getById(id);
        return ResponseEntity
                .status(HttpStatus.FOUND)
                .body(ApiResponse.ok(res));
    }

    @GetMapping("/detail/{id}")
    public ResponseEntity<ApiResponse<StaffPermissionBindingDetailedRes>> getByIdDetailed(@PathVariable UUID id) {
        StaffPermissionBindingDetailedRes res = spbService.getByIdDetailed(id);
        return ResponseEntity
                .status(HttpStatus.FOUND)
                .body(ApiResponse.ok(res));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<StaffPermissionBindingDetailedRes>> create(@RequestBody StaffPermissionBindingReq req) {
        StaffPermissionBindingDetailedRes res = spbService.create(req);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.ok(res));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<StaffPermissionBindingDetailedRes>> update(@PathVariable UUID id, @RequestBody StaffPermissionBindingReq req) {
        StaffPermissionBindingDetailedRes res = spbService.update(id, req);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(res));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> delete(@PathVariable UUID id) {
        String res = spbService.delete(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(res));
    }
}
