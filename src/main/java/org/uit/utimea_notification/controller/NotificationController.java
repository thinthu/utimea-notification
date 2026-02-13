package org.uit.utimea_notification.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.uit.utimea_notification.dto.request.NotificationRequest;
import org.uit.utimea_notification.dto.response.NotificationResponse;
import org.uit.utimea_notification.service.NotificationService;

import java.util.List;

@RestController
@RequestMapping("/api/notifications")
@RequiredArgsConstructor
public class NotificationController {

    private final NotificationService notificationService;

    @PostMapping
    public ResponseEntity<NotificationResponse> create(@RequestBody NotificationRequest request) {
        NotificationResponse response = notificationService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<NotificationResponse> findById(@PathVariable String id) {
        NotificationResponse response = notificationService.findById(id);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<NotificationResponse> update(
            @PathVariable String id,
            @RequestBody NotificationRequest request) {
        NotificationResponse response = notificationService.update(id, request);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        notificationService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<List<NotificationResponse>> getAll() {
        List<NotificationResponse> response = notificationService.getAll();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/teacher/{teacherId}")
    public ResponseEntity<List<NotificationResponse>> getByTeacherId(@PathVariable Long teacherId) {
        List<NotificationResponse> response = notificationService.getByTeacherId(teacherId);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/timetable-info/{timetableInfoId}")
    public ResponseEntity<List<NotificationResponse>> getByTimetableInfoId(@PathVariable Long timetableInfoId) {
        List<NotificationResponse> response = notificationService.getByTimetableInfoId(timetableInfoId);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/major-section/{majorSectionId}")
    public ResponseEntity<List<NotificationResponse>> getByMajorSectionId(@PathVariable Long majorSectionId) {
        List<NotificationResponse> response = notificationService.getByMajorSectionId(majorSectionId);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/action/{action}")
    public ResponseEntity<List<NotificationResponse>> getByAction(@PathVariable String action) {
        List<NotificationResponse> response = notificationService.getByAction(action);
        return ResponseEntity.ok(response);
    }
}
