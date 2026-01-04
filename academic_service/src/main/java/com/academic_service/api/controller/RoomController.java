package com.academic_service.api.controller;

import com.academic_service.api.dto.Room.RoomReq;
import com.academic_service.api.dto.Room.RoomRes;
import com.academic_service.api.dto.Room.RoomUpdateReq;
import com.academic_service.domain.service.RoomService;
import com.common.api.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/room")
public class RoomController {
    private final RoomService roomService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<RoomRes>>> getAll() {
        List<RoomRes> list = roomService.getAll();
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(list));
    }

    @GetMapping("{id}")
    public ResponseEntity<ApiResponse<RoomRes>> getById(@PathVariable String id) {
        RoomRes entity = roomService.getById(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(entity));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<RoomRes>> create(@RequestBody @Valid RoomReq req) {
        RoomRes entity = roomService.create(req);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.ok(entity));
    }

    @PutMapping("{id}")
    public ResponseEntity<ApiResponse<RoomRes>> update(
            @PathVariable String id,
            @RequestBody RoomUpdateReq req
    ) {
        RoomRes entity = roomService.update(id, req);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(entity));
    }

    @DeleteMapping("{id}")
    public ResponseEntity<ApiResponse<String>> delete(@PathVariable String id) {
        String message = roomService.delete(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(message));
    }
}