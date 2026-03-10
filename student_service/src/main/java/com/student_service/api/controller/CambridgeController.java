package com.student_service.api.controller;

import com.common.api.ApiResponse;
import com.student_service.api.dto.Cambridge.CambridgeDetailedRes;
import com.student_service.api.dto.Cambridge.CambridgeReq;
import com.student_service.api.dto.Cambridge.CambridgeRes;
import com.student_service.api.dto.Cambridge.CambridgeUpdateReq;
import com.student_service.domain.service.interfaces.CambridgeServiceInterface;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/cambridge")
public class CambridgeController {

    private final CambridgeServiceInterface cambridgeService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<CambridgeRes>>> getAll() {
        List<CambridgeRes> res = cambridgeService.getAll();
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(res));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<CambridgeRes>> getById(@PathVariable Integer id) {
        CambridgeRes res = cambridgeService.getById(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(res));
    }

    @GetMapping("/detailed")
    public ResponseEntity<ApiResponse<List<CambridgeDetailedRes>>> getAllDetailed() {
        List<CambridgeDetailedRes> res = cambridgeService.getAllDetailed();
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(res));
    }

    @GetMapping("/{id}/detailed")
    public ResponseEntity<ApiResponse<CambridgeDetailedRes>> getByIdDetailed(@PathVariable Integer id) {
        CambridgeDetailedRes res = cambridgeService.getByIdDetailed(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(res));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<CambridgeRes>> create(@RequestBody @Valid CambridgeReq req) {
        CambridgeRes res = cambridgeService.create(req);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(res));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<CambridgeRes>> update(
            @PathVariable Integer id,
            @RequestBody @Valid CambridgeUpdateReq req
    ) {
        CambridgeRes res = cambridgeService.update(id, req);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(res));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> delete(@PathVariable Integer id) {
        String res = cambridgeService.delete(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.success(res));
    }
}
