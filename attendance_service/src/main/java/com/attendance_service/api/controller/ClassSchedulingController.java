package com.attendance_service.api.controller;

import com.attendance_service.api.dto.ClassScheduling.ClassSchedulingReq;
import com.attendance_service.api.dto.ClassScheduling.ClassSchedulingRes;
import com.attendance_service.domain.service.interfaces.ClassSchedulingServiceInterface;
import com.common.api.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/class-scheduling")
public class ClassSchedulingController {

    private final ClassSchedulingServiceInterface classSchedulingService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<ClassSchedulingRes>>> getAll() {
        List<ClassSchedulingRes> res = classSchedulingService.getAll();
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(res));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ClassSchedulingRes>> getById(@PathVariable String id) {
        ClassSchedulingRes res = classSchedulingService.getById(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(res));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<ClassSchedulingRes>> create(@RequestBody @Valid ClassSchedulingReq req) {
        ClassSchedulingRes res = classSchedulingService.create(req);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(res));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<ClassSchedulingRes>> update(@PathVariable String id, @RequestBody @Valid ClassSchedulingReq req) {
        ClassSchedulingRes res = classSchedulingService.update(id, req);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(res));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> delete(@PathVariable String id) {
        String res = classSchedulingService.delete(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(res));
    }
}
