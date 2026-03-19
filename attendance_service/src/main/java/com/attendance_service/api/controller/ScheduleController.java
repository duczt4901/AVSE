package com.attendance_service.api.controller;

import com.attendance_service.api.dto.Schedule.ScheduleReq;
import com.attendance_service.api.dto.Schedule.ScheduleRes;
import com.attendance_service.domain.service.interfaces.ScheduleServiceInterface;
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
@RequestMapping("/schedule")
public class ScheduleController {

    private final ScheduleServiceInterface scheduleService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<ScheduleRes>>> getAll() {
        List<ScheduleRes> res = scheduleService.getAll();
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(res));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ScheduleRes>> getById(@PathVariable UUID id) {
        ScheduleRes res = scheduleService.getById(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(res));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<ScheduleRes>> create(@RequestBody @Valid ScheduleReq req) {
        ScheduleRes res = scheduleService.create(req);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(res));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<ScheduleRes>> update(@PathVariable UUID id, @RequestBody @Valid ScheduleReq req) {
        ScheduleRes res = scheduleService.update(id, req);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(res));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> delete(@PathVariable UUID id) {
        String res = scheduleService.delete(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(res));
    }
}
