package com.academic_service.api.controller;

import com.academic_service.api.dto.AcademicYear.AcademicYearReq;
import com.academic_service.api.dto.AcademicYear.AcademicYearRes;
import com.academic_service.api.dto.AcademicYear.AcademicYearUpdateReq;
import com.academic_service.domain.service.AcademicYearService;
import com.academic_service.domain.service.interfaces.AcademicYearServiceInterface;
import com.common.api.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/academic-year")
public class AcademicYearController {
    private final AcademicYearServiceInterface academicYearService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<AcademicYearRes>>> getAll() {
        List<AcademicYearRes> list = academicYearService.getAll();
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(list));
    }

    @GetMapping("{id}")
    public ResponseEntity<ApiResponse<AcademicYearRes>> getById(@PathVariable Integer id) {
        AcademicYearRes entity = academicYearService.getById(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(entity));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<AcademicYearRes>> create(@RequestBody AcademicYearReq req) {
        AcademicYearRes entity = academicYearService.create(req);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(entity));
    }

    @PutMapping("{id}")
    public ResponseEntity<ApiResponse<AcademicYearRes>> update(
            @PathVariable Integer id,
            @RequestBody AcademicYearUpdateReq req
    ) {
        AcademicYearRes entity = academicYearService.update(id, req);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(entity));
    }

    @DeleteMapping("{id}")
    public ResponseEntity<ApiResponse<String>> delete(@PathVariable Integer id) {
        String message = academicYearService.delete(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(message));
    }
}