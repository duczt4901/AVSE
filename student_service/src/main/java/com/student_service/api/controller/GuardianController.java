package com.student_service.api.controller;

import com.common.api.ApiResponse;
import com.student_service.api.dto.Guardian.*;
import com.student_service.domain.service.interfaces.GuardianServiceInterface;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/guardian")
public class GuardianController {

    private final GuardianServiceInterface guardianService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<GuardianRes>>> getAll() {
        List<GuardianRes> res = guardianService.getAll();
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(res));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<GuardianRes>> getById(@PathVariable UUID id) {
        GuardianRes res = guardianService.getById(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(res));
    }

    @GetMapping("/{id}/detail")
    public ResponseEntity<ApiResponse<GuardianDetailedRes>> getByIdDetailed(@PathVariable UUID id){
        GuardianDetailedRes res = guardianService.getByIdDetailed(id);
        return ResponseEntity
                .status(HttpStatus.FOUND)
                .body(ApiResponse.ok(res));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<GuardianRes>> create(@RequestBody @Valid GuardianReq req) {
        GuardianRes res = guardianService.create(req);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(res));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<GuardianRes>> update(
            @PathVariable UUID id,
            @RequestBody @Valid GuardianReq req
    ) {
        GuardianRes res = guardianService.update(id, req);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(res));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> delete(@PathVariable UUID id) {
        String res = guardianService.delete(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.success(res));
    }
}
