package com.academic_service.api.controller;

import com.academic_service.api.dto.Period.PeriodReq;
import com.academic_service.api.dto.Period.PeriodRes;
import com.academic_service.api.dto.Period.PeriodUpdateReq;
import com.academic_service.domain.service.PeriodService;
import com.common.api.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/period")
public class PeriodController {
    private final PeriodService periodService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<PeriodRes>>> getAll() {
        List<PeriodRes> list = periodService.getAll();
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(list));
    }

    @GetMapping("{id}")
    public ResponseEntity<ApiResponse<PeriodRes>> getById(@PathVariable String id) {
        PeriodRes entity = periodService.getById(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(entity));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<PeriodRes>> create(@RequestBody PeriodReq req) {
        PeriodRes entity = periodService.create(req);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(entity));
    }

    @PutMapping("{id}")
    public ResponseEntity<ApiResponse<PeriodRes>> update(
            @PathVariable String id,
            @RequestBody PeriodUpdateReq req
    ) {
        PeriodRes entity = periodService.update(id, req);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(entity));
    }

    @DeleteMapping("{id}")
    public ResponseEntity<ApiResponse<String>> delete(@PathVariable String id) {
        String message = periodService.delete(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(message));
    }
}