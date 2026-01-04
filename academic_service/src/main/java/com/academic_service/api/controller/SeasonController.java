package com.academic_service.api.controller;

import com.academic_service.api.dto.Season.SeasonReq;
import com.academic_service.api.dto.Season.SeasonRes;
import com.academic_service.api.dto.Season.SeasonUpdateReq;
import com.academic_service.domain.service.SeasonService;
import com.common.api.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/season")
public class SeasonController {
    private final SeasonService seasonService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<SeasonRes>>> getAll() {
        List<SeasonRes> list = seasonService.getAll();
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(list));
    }

    @GetMapping("{id}")
    public ResponseEntity<ApiResponse<SeasonRes>> getById(@PathVariable Integer id) {
        SeasonRes entity = seasonService.getById(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(entity));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<SeasonRes>> create(@RequestBody SeasonReq req) {
        SeasonRes entity = seasonService.create(req);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(entity));
    }

    @PutMapping("{id}")
    public ResponseEntity<ApiResponse<SeasonRes>> update(
            @PathVariable Integer id,
            @RequestBody SeasonUpdateReq req
    ) {
        SeasonRes entity = seasonService.update(id, req);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(entity));
    }

    @DeleteMapping("{id}")
    public ResponseEntity<ApiResponse<String>> delete(@PathVariable Integer id) {
        String message = seasonService.delete(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(message));
    }
}