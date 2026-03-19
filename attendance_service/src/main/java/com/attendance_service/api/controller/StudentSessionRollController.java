package com.attendance_service.api.controller;

import com.attendance_service.api.dto.StudentSessionRoll.StudentSessionRollReq;
import com.attendance_service.api.dto.StudentSessionRoll.StudentSessionRollRes;
import com.attendance_service.domain.service.interfaces.StudentSessionRollServiceInterface;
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
@RequestMapping("/student-session-roll")
public class StudentSessionRollController {

    private final StudentSessionRollServiceInterface studentSessionRollService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<StudentSessionRollRes>>> getAll() {
        List<StudentSessionRollRes> res = studentSessionRollService.getAll();
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(res));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<StudentSessionRollRes>> getById(@PathVariable UUID id) {
        StudentSessionRollRes res = studentSessionRollService.getById(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(res));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<StudentSessionRollRes>> create(@RequestBody @Valid StudentSessionRollReq req) {
        StudentSessionRollRes res = studentSessionRollService.create(req);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(res));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<StudentSessionRollRes>> update(@PathVariable UUID id, @RequestBody @Valid StudentSessionRollReq req) {
        StudentSessionRollRes res = studentSessionRollService.update(id, req);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(res));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> delete(@PathVariable UUID id) {
        String res = studentSessionRollService.delete(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(res));
    }
}
