package com.attendance_service.api.controller;

import com.attendance_service.api.dto.Session.SessionReq;
import com.attendance_service.api.dto.Session.SessionRes;
import com.attendance_service.domain.service.interfaces.SessionServiceInterface;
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
@RequestMapping("/session")
public class SessionController {

    private final SessionServiceInterface sessionService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<SessionRes>>> getAll() {
        List<SessionRes> res = sessionService.getAll();
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(res));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<SessionRes>> getById(@PathVariable UUID id) {
        SessionRes res = sessionService.getById(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(res));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<SessionRes>> create(@RequestBody @Valid SessionReq req) {
        SessionRes res = sessionService.create(req);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(res));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<SessionRes>> update(@PathVariable UUID id, @RequestBody @Valid SessionReq req) {
        SessionRes res = sessionService.update(id, req);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(res));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> delete(@PathVariable UUID id) {
        String res = sessionService.delete(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(res));
    }
}
