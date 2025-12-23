package com.staff_service.api.controller;

import com.common.api.ApiResponse;
import com.staff_service.api.dto.Role.*;
import com.staff_service.domain.service.RoleService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/role")
public class RoleController {
    private final RoleService roleService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<RoleRes>>> getAll() {
        List<RoleRes> list = roleService.getAll();
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(list));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<RoleRes>> getById(@PathVariable String id) {
        RoleRes res = roleService.getById(id);
        return ResponseEntity
                .status(HttpStatus.FOUND)
                .body(ApiResponse.ok(res));
    }

    @GetMapping("/detail/{id}")
    public ResponseEntity<ApiResponse<RoleDetailedRes>> getByIdDetailed(@PathVariable String id) {
        RoleDetailedRes res = roleService.getByIdDetailed(id);
        return ResponseEntity
                .status(HttpStatus.FOUND)
                .body(ApiResponse.ok(res));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<RoleDetailedRes>> create(@RequestBody @Valid RoleReq entity) {
        RoleDetailedRes res = roleService.create(entity);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.ok(res));
    }

    @PutMapping("{id}")
    public ResponseEntity<ApiResponse<RoleDetailedRes>> update (
            @PathVariable String id,
            @RequestBody @Valid RoleUpdateReq entity
    ) {
        RoleDetailedRes res = roleService.update(id, entity);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(res));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<RoleRes>> delete(@PathVariable String id) {
        String deletedMessage = roleService.delete(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.success(deletedMessage));
    }
}
