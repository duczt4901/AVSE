package com.academic_service.api.controller;

import com.academic_service.api.dto.Course.CourseReq;
import com.academic_service.api.dto.Course.CourseRes;
import com.academic_service.api.dto.Course.CourseUpdateReq;
import com.academic_service.domain.service.CourseService;
import com.common.api.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/course")
public class CourseController {
    private final CourseService courseService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<CourseRes>>> getAll() {
        List<CourseRes> list = courseService.getAll();
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(list));
    }

    @GetMapping("{id}")
    public ResponseEntity<ApiResponse<CourseRes>> getById(@PathVariable UUID id) {
        CourseRes entity = courseService.getById(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(entity));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<CourseRes>> create(@RequestBody CourseReq req) {
        CourseRes entity = courseService.create(req);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(entity));
    }

    @PutMapping("{id}")
    public ResponseEntity<ApiResponse<CourseRes>> update(
            @PathVariable UUID id,
            @RequestBody CourseUpdateReq req
    ) {
        CourseRes entity = courseService.update(id, req);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(entity));
    }

    @DeleteMapping("{id}")
    public ResponseEntity<ApiResponse<String>> delete(@PathVariable UUID id) {
        String message = courseService.delete(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(message));
    }
}