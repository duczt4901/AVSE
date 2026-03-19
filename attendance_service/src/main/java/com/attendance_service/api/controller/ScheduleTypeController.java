package com.attendance_service.api.controller;

import com.attendance_service.api.dto.ScheduleType.ScheduleTypeReq;
import com.attendance_service.api.dto.ScheduleType.ScheduleTypeRes;
import com.attendance_service.domain.service.interfaces.ScheduleTypeServiceInterface;
import com.common.api.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/schedule-type")
public class ScheduleTypeController {

    private final ScheduleTypeServiceInterface scheduleTypeService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<ScheduleTypeRes>>> getAll() {
        List<ScheduleTypeRes> res = scheduleTypeService.getAll();
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(res));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ScheduleTypeRes>> getById(@PathVariable String id) {
        ScheduleTypeRes res = scheduleTypeService.getById(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(res));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<ScheduleTypeRes>> create(@RequestBody @Valid ScheduleTypeReq req) {
        ScheduleTypeRes res = scheduleTypeService.create(req);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(res));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<ScheduleTypeRes>> update(@PathVariable String id, @RequestBody @Valid ScheduleTypeReq req) {
        ScheduleTypeRes res = scheduleTypeService.update(id, req);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(res));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> delete(@PathVariable String id) {
        String res = scheduleTypeService.delete(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(res));
    }
}
