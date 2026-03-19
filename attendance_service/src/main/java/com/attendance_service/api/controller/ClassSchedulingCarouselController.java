package com.attendance_service.api.controller;

import com.attendance_service.api.dto.ClassSchedulingCarousel.ClassSchedulingCarouselReq;
import com.attendance_service.api.dto.ClassSchedulingCarousel.ClassSchedulingCarouselRes;
import com.attendance_service.domain.service.interfaces.ClassSchedulingCarouselServiceInterface;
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
@RequestMapping("/class-scheduling-carousel")
public class ClassSchedulingCarouselController {

    private final ClassSchedulingCarouselServiceInterface classSchedulingCarouselService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<ClassSchedulingCarouselRes>>> getAll() {
        List<ClassSchedulingCarouselRes> res = classSchedulingCarouselService.getAll();
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(res));
    }

    @GetMapping("/{classSectionId}/{classSchedulingId}")
    public ResponseEntity<ApiResponse<ClassSchedulingCarouselRes>> getById(
            @PathVariable UUID classSectionId,
            @PathVariable Integer classSchedulingId
    ) {
        ClassSchedulingCarouselRes res = classSchedulingCarouselService.getById(classSectionId, classSchedulingId);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(res));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<ClassSchedulingCarouselRes>> create(@RequestBody @Valid ClassSchedulingCarouselReq req) {
        ClassSchedulingCarouselRes res = classSchedulingCarouselService.create(req);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(res));
    }

    @PutMapping("/{classSectionId}/{classSchedulingId}")
    public ResponseEntity<ApiResponse<ClassSchedulingCarouselRes>> update(
            @PathVariable UUID classSectionId,
            @PathVariable Integer classSchedulingId,
            @RequestBody @Valid ClassSchedulingCarouselReq req
    ) {
        ClassSchedulingCarouselRes res = classSchedulingCarouselService.update(classSectionId, classSchedulingId, req);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(res));
    }

    @DeleteMapping("/{classSectionId}/{classSchedulingId}")
    public ResponseEntity<ApiResponse<String>> delete(
            @PathVariable UUID classSectionId,
            @PathVariable Integer classSchedulingId
    ) {
        String res = classSchedulingCarouselService.delete(classSectionId, classSchedulingId);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(res));
    }
}
