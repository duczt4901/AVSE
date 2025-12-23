package com.staff_service.api.controller;

import com.common.api.ApiResponse;
import com.common.api.PageResponse;
import com.staff_service.api.dto.StaffPermissionGlobal.*;
import com.staff_service.domain.service.StaffPermissionGlobalService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/staff-permission-global")
public class StaffPermissionGlobalController {
    private final StaffPermissionGlobalService staffPermissionGlobalService;

    @GetMapping("/by-staff")
    public ResponseEntity<ApiResponse<List<StaffPermissionGlobalDetailedByStaffRes>>> getAllRoleOfStaffs () {
        List<StaffPermissionGlobalDetailedByStaffRes> list =  staffPermissionGlobalService.getAllRoleOfStaffs();
        return ResponseEntity
                .status(HttpStatus.FOUND)
                .body(ApiResponse.ok(list));
    }

    @GetMapping("/by-role")
    public ResponseEntity<ApiResponse<List<StaffPermissionGlobalDetailedByRoleRes>>> getAllStaffOfRoles () {
        List<StaffPermissionGlobalDetailedByRoleRes> list =  staffPermissionGlobalService.getAllStaffOfRoles();
        return ResponseEntity
                .status(HttpStatus.FOUND)
                .body(ApiResponse.ok(list));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<PageResponse<StaffPermissionGlobalDetailedRes>>> filter(
            @ModelAttribute StaffPermissionGlobalFilterReq filter
    ) {
        var res = staffPermissionGlobalService.filter(filter);
        return ResponseEntity.ok(ApiResponse.ok(res));
    }

    @GetMapping("{key1}/{key2}")
    public ResponseEntity<ApiResponse<StaffPermissionGlobalRes>> getById (
            @PathVariable String key1,
            @PathVariable UUID key2
    ) {
        StaffPermissionGlobalRes res = staffPermissionGlobalService.getById(key1, key2);

        return ResponseEntity
                .status(HttpStatus.FOUND)
                .body(ApiResponse.ok(res));
    }

    @GetMapping("/detail/{key1}/{key2}")
    public ResponseEntity<ApiResponse<StaffPermissionGlobalDetailedRes>> getByIdDetailed(
            @PathVariable String key1,
            @PathVariable UUID key2
    ) {
        StaffPermissionGlobalDetailedRes res = staffPermissionGlobalService.getByIdDetailed(key1, key2);
        return ResponseEntity
                .status(HttpStatus.FOUND)
                .body(ApiResponse.ok(res));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<StaffPermissionGlobalDetailedRes>> create (@RequestBody @Valid StaffPermissionGlobalReq req) {
        StaffPermissionGlobalDetailedRes res = staffPermissionGlobalService.create(req);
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

    @DeleteMapping("{key1}/{key2}")
    public ResponseEntity<ApiResponse<String>> delete (
            @PathVariable String key1,
            @PathVariable UUID key2
    ) {
        String deletedMessage = staffPermissionGlobalService.delete(key1, key2);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.success(deletedMessage));
    }
}
