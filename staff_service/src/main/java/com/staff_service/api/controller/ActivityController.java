package com.staff_service.api.controller;

import com.common.api.ApiResponse;
import com.staff_service.api.dto.Activity.*;
import com.staff_service.domain.service.ActivityService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/activity")
public class ActivityController {
    private final ActivityService activityService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<ActivityDetailedRes>>> getAll() {
        List<ActivityDetailedRes> list = activityService.getAll();
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(list));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ActivityRes>> getById(@PathVariable String id) {
        ActivityRes res = activityService.getById(id);
        return ResponseEntity
                .status(HttpStatus.FOUND)
                .body(ApiResponse.ok(res));
    }

    @GetMapping("/{id}/detail")
    public ResponseEntity<ApiResponse<ActivityDetailedRes>> getByIdDetailed(@PathVariable String id) {
        ActivityDetailedRes res = activityService.getByIdDetailed(id);
        return ResponseEntity
                .status(HttpStatus.FOUND)
                .body(ApiResponse.ok(res));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<ActivityDetailedRes>> create(@RequestBody @Valid ActivityReq req) {
        ActivityDetailedRes res = activityService.create(req);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.ok(res));
    }

    @PutMapping("{id}")
    public ResponseEntity<ApiResponse<ActivityDetailedRes>> update(
            @PathVariable String id,
            @RequestBody @Valid ActivityUpdateReq req
    ) {
        ActivityDetailedRes res = activityService.update(id, req);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(res));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> delete(@PathVariable String id) {
        String deletedMessage = activityService.delete(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.success(deletedMessage));
    }
}
