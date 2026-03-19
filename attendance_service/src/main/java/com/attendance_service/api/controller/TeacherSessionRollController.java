package com.attendance_service.api.controller;

import com.attendance_service.api.dto.TeacherSessionRoll.TeacherSessionRollReq;
import com.attendance_service.api.dto.TeacherSessionRoll.TeacherSessionRollRes;
import com.attendance_service.domain.service.interfaces.TeacherSessionRollServiceInterface;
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
@RequestMapping("/teacher-session-roll")
public class TeacherSessionRollController {

    private final TeacherSessionRollServiceInterface teacherSessionRollService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<TeacherSessionRollRes>>> getAll() {
        List<TeacherSessionRollRes> res = teacherSessionRollService.getAll();
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(res));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<TeacherSessionRollRes>> getById(@PathVariable UUID id) {
        TeacherSessionRollRes res = teacherSessionRollService.getById(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(res));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<TeacherSessionRollRes>> create(@RequestBody @Valid TeacherSessionRollReq req) {
        TeacherSessionRollRes res = teacherSessionRollService.create(req);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(res));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<TeacherSessionRollRes>> update(@PathVariable UUID id, @RequestBody @Valid TeacherSessionRollReq req) {
        TeacherSessionRollRes res = teacherSessionRollService.update(id, req);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(res));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> delete(@PathVariable UUID id) {
        String res = teacherSessionRollService.delete(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(res));
    }
}
