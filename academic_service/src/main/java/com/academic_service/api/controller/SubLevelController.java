package com.academic_service.api.controller;

import com.academic_service.api.dto.SubLevel.SubLevelReq;
import com.academic_service.api.dto.SubLevel.SubLevelRes;
import com.academic_service.api.dto.SubLevel.SubLevelUpdateReq;
import com.academic_service.domain.service.SubLevelService;
import com.common.api.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/activity")
public class SubLevelController {
    private final SubLevelService subLevelService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<SubLevelRes>>> getAll(){
        List<SubLevelRes> list = subLevelService.getAll();
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(list));
    }

    @GetMapping("{id}")
    public ResponseEntity<ApiResponse<SubLevelRes>> getAll(@PathVariable String id){
        SubLevelRes entity = subLevelService.getById(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(entity));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<SubLevelRes>> create(@RequestBody SubLevelReq req){
        SubLevelRes entity = subLevelService.create(req);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(entity));
    }

    @PutMapping("{id}")
    public ResponseEntity<ApiResponse<SubLevelRes>> create(@PathVariable String id, @RequestBody SubLevelUpdateReq req){
        SubLevelRes entity = subLevelService.update(id, req);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(entity));
    }

    @DeleteMapping("{id}")
    public ResponseEntity<ApiResponse<String>> create(@PathVariable String id){
        String message = subLevelService.delete(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(message));
    }


}
