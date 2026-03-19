package com.attendance_service.api.controller;

import com.attendance_service.api.dto.Event.EventReq;
import com.attendance_service.api.dto.Event.EventRes;
import com.attendance_service.domain.service.interfaces.EventServiceInterface;
import com.common.api.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/event")
public class EventController {

    private final EventServiceInterface eventService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<EventRes>>> getAll() {
        List<EventRes> res = eventService.getAll();
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(res));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<EventRes>> getById(@PathVariable Integer id) {
        EventRes res = eventService.getById(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(res));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<EventRes>> create(@RequestBody @Valid EventReq req) {
        EventRes res = eventService.create(req);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(res));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<EventRes>> update(@PathVariable Integer id, @RequestBody @Valid EventReq req) {
        EventRes res = eventService.update(id, req);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(res));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> delete(@PathVariable Integer id) {
        String res = eventService.delete(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.ok(res));
    }
}
