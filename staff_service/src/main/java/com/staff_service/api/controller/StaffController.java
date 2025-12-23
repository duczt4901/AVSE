package com.staff_service.api.controller;

import com.common.api.ApiResponse;
import com.common.api.PageResponse;
import com.staff_service.api.dto.Staff.*;
import com.staff_service.domain.service.StaffService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/staff")
public class StaffController {
    private final StaffService staffService;

    @GetMapping
    public ResponseEntity<ApiResponse<PageResponse<StaffRes>>> filter(
            @ModelAttribute StaffFilterReq filter
    ) {
        var res = staffService.filter(filter);
        return ResponseEntity.ok(ApiResponse.ok(res));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<StaffRes>> getById(@PathVariable UUID id) {
        StaffRes res = staffService.getById(id);
        return ResponseEntity
                .status(HttpStatus.FOUND)
                .body(ApiResponse.ok(res));
    }

    @GetMapping("/detail/{id}")
    public ResponseEntity<ApiResponse<StaffDetailedRes>> getByIdDetailed(@PathVariable UUID id) {
        StaffDetailedRes res = staffService.getByIdDetailed(id);
        return ResponseEntity
                .status(HttpStatus.FOUND)
                .body(ApiResponse.ok(res));
    }


    @PostMapping
    public ResponseEntity<ApiResponse<StaffDetailedRes>> create(@RequestBody @Valid StaffReq req) {
        StaffDetailedRes res = staffService.create(req);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.ok(res));
    }

    @PutMapping("{id}")
    public ResponseEntity<ApiResponse<StaffDetailedRes>> update(
            @PathVariable UUID id,
            @RequestBody @Valid StaffUpdateReq req
    ) {
        StaffDetailedRes res = staffService.update(id, req);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(res));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<StaffRes>> delete(@PathVariable UUID id) {
        String deletedMessage = staffService.delete(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.success(deletedMessage));
    }
}
