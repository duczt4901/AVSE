package com.staff_service.api.controller;

import com.common.api.ApiResponse;
import com.common.api.PageResponse;
import com.staff_service.api.dto.Staff.*;
import com.staff_service.domain.service.interfaces.StaffServiceInterface;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/staff")
public class StaffController {
    private final StaffServiceInterface staffServiceInterface;

    @GetMapping
    public ResponseEntity<ApiResponse<PageResponse<StaffRes>>> filter(
            @ModelAttribute StaffFilterReq filter
    ) {
        var res = staffServiceInterface.filter(filter);
        return ResponseEntity.ok(ApiResponse.ok(res));
    }

    @GetMapping("/identity/{id}")
    public ResponseEntity<ApiResponse<IdentityRes>> getByIdentity(@PathVariable UUID id) {
        IdentityRes res = staffServiceInterface.getIdentity(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(res));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<StaffRes>> getById(@PathVariable UUID id) {
        StaffRes res = staffServiceInterface.getById(id);
        return ResponseEntity
                .status(HttpStatus.FOUND)
                .body(ApiResponse.ok(res));
    }

    @GetMapping("/{id}/detail")
    public ResponseEntity<ApiResponse<StaffDetailedRes>> getByIdDetailed(@PathVariable UUID id) {
        StaffDetailedRes res = staffServiceInterface.getByIdDetailed(id);
        return ResponseEntity
                .status(HttpStatus.FOUND)
                .body(ApiResponse.ok(res));
    }


    @PostMapping
    public ResponseEntity<ApiResponse<StaffDetailedRes>> create(@RequestBody @Valid StaffReq req) {
        StaffDetailedRes res = staffServiceInterface.create(req);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.ok(res));
    }

    @PutMapping("{id}")
    public ResponseEntity<ApiResponse<StaffDetailedRes>> update(
            @PathVariable UUID id,
            @RequestBody @Valid StaffUpdateReq req
    ) {
        StaffDetailedRes res = staffServiceInterface.update(id, req);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(res));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<StaffRes>> delete(@PathVariable UUID id) {
        String deletedMessage = staffServiceInterface.delete(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.success(deletedMessage));
    }
}
