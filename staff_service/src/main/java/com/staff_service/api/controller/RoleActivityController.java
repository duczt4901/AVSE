package com.staff_service.api.controller;

import com.common.api.ApiResponse;
import com.staff_service.api.dto.RoleActivity.*;
import com.staff_service.domain.service.interfaces.RoleActivityServiceInterface;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/role-activity")
public class RoleActivityController {
    private final RoleActivityServiceInterface roleActivityService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<RoleActivityDetailedRes>>> getAll () {
        List<RoleActivityDetailedRes> list = roleActivityService.getAll();
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(list));
    }

    @GetMapping("/{key1}/{key2}")
    public ResponseEntity<ApiResponse<RoleActivityRes>> getById (
            @PathVariable String key1,
            @PathVariable String key2
    ) {
        RoleActivityRes res = roleActivityService.getById(key1, key2);

        return ResponseEntity
                .status(HttpStatus.FOUND)
                .body(ApiResponse.ok(res));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<RoleActivityRes>> create (@RequestBody @Valid RoleActivityReq req) {
        RoleActivityRes res = roleActivityService.create(req);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.ok(res));
    }

//    @PutMapping
//    public ResponseEntity<ApiResponse<RoleActivityRes>> update(@RequestBody @Valid RoleActivityReq activity) {
//        RoleActivityRes res = roleActivityService.update(activity);
//        return ResponseEntity
//                .status(HttpStatus.OK)
//                .body(ApiResponse.ok(res));
//    }

    @DeleteMapping("/{key1}/{key2}")
    public ResponseEntity<ApiResponse<RoleActivityRes>> delete (
            @PathVariable String key1,
            @PathVariable String key2
    ) {
        String deletedMessage = roleActivityService.delete(key1, key2);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.success(deletedMessage));
    }
}
