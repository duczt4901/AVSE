package com.academic_service.api.controller;

import com.academic_service.api.dto.Term.TermReq;
import com.academic_service.api.dto.Term.TermRes;
import com.academic_service.api.dto.Term.TermUpdateReq;
import com.academic_service.domain.service.TermService;
import com.common.api.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/term")
public class TermController {
    private final TermService termService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<TermRes>>> getAll() {
        List<TermRes> list = termService.getAll();
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(list));
    }

    @GetMapping("{id}")
    public ResponseEntity<ApiResponse<TermRes>> getById(@PathVariable UUID id) {
        TermRes entity = termService.getById(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(entity));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<TermRes>> create(@RequestBody TermReq req) {
        TermRes entity = termService.create(req);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(entity));
    }

    @PutMapping("{id}")
    public ResponseEntity<ApiResponse<TermRes>> update(
            @PathVariable UUID id,
            @RequestBody TermUpdateReq req
    ) {
        TermRes entity = termService.update(id, req);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(entity));
    }

    @DeleteMapping("{id}")
    public ResponseEntity<ApiResponse<String>> delete(@PathVariable UUID id) {
        String message = termService.delete(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(message));
    }
}