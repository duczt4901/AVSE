package com.attendance_service.api.controller;

import com.attendance_service.api.dto.SessionStatus.SessionStatusReq;
import com.attendance_service.api.dto.SessionStatus.SessionStatusRes;
import com.attendance_service.domain.service.interfaces.SessionStatusServiceInterface;
import com.common.api.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/session-status")
public class SessionStatusController {

    private final SessionStatusServiceInterface sessionStatusService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<SessionStatusRes>>> getAll() {
        List<SessionStatusRes> res = sessionStatusService.getAll();
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(res));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<SessionStatusRes>> getById(@PathVariable String id) {
        SessionStatusRes res = sessionStatusService.getById(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(res));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<SessionStatusRes>> create(@RequestBody @Valid SessionStatusReq req) {
        SessionStatusRes res = sessionStatusService.create(req);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(res));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<SessionStatusRes>> update(@PathVariable String id, @RequestBody @Valid SessionStatusReq req) {
        SessionStatusRes res = sessionStatusService.update(id, req);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(res));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> delete(@PathVariable String id) {
        String res = sessionStatusService.delete(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(res));
    }
}
