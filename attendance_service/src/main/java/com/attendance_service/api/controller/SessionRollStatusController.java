package com.attendance_service.api.controller;

import com.attendance_service.api.dto.SessionRollStatus.SessionRollStatusReq;
import com.attendance_service.api.dto.SessionRollStatus.SessionRollStatusRes;
import com.attendance_service.domain.service.interfaces.SessionRollStatusServiceInterface;
import com.common.api.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/session-roll-status")
public class SessionRollStatusController {

    private final SessionRollStatusServiceInterface sessionRollStatusService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<SessionRollStatusRes>>> getAll() {
        List<SessionRollStatusRes> res = sessionRollStatusService.getAll();
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(res));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<SessionRollStatusRes>> getById(@PathVariable String id) {
        SessionRollStatusRes res = sessionRollStatusService.getById(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(res));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<SessionRollStatusRes>> create(@RequestBody @Valid SessionRollStatusReq req) {
        SessionRollStatusRes res = sessionRollStatusService.create(req);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(res));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<SessionRollStatusRes>> update(@PathVariable String id, @RequestBody @Valid SessionRollStatusReq req) {
        SessionRollStatusRes res = sessionRollStatusService.update(id, req);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(res));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> delete(@PathVariable String id) {
        String res = sessionRollStatusService.delete(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(res));
    }
}
