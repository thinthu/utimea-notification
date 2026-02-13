package org.uit.utimea_notification.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;
import org.uit.utimea_notification.dto.request.NotificationRequest;
import org.uit.utimea_notification.dto.response.NotificationResponse;
import org.uit.utimea_notification.entity.Notification;
import org.uit.utimea_notification.mapper.NotificationMapper;
import org.uit.utimea_notification.repository.NotificationRepository;
import org.uit.utimea_notification.service.NotificationService;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class NotificationServiceImpl implements NotificationService {

    private final NotificationRepository repository;
    private final NotificationMapper mapper;

    @Override
    public NotificationResponse create(NotificationRequest request) {
        try {
            log.info("Creating notification: action={}, teacherId={}, timetableInfoId={}, majorSectionId={}", 
                    request.action(), request.teacherId(), request.timetableInfoId(), request.majorSectionId());
            Notification entity = mapper.toEntity(request);
            Notification saved = repository.save(entity);
            log.info("Notification created successfully with id: {}", saved.getId());
            return mapper.toResponse(saved);
        } catch (DataAccessException e) {
            log.error("Database error while creating notification", e);
            throw new RuntimeException("Failed to save notification. Please check MongoDB permissions. User must have 'readWrite' role on the 'utimea-notification' database. Error: " + e.getMessage(), e);
        } catch (Exception e) {
            log.error("Unexpected error while creating notification", e);
            throw new RuntimeException("Failed to create notification: " + e.getMessage(), e);
        }
    }

    @Override
    public NotificationResponse findById(String id) {
        Notification entity = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Notification not found with id: " + id));
        return mapper.toResponse(entity);
    }

    @Override
    public NotificationResponse update(String id, NotificationRequest request) {
        Notification entity = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Notification not found with id: " + id));
        mapper.updateEntity(entity, request);
        Notification updated = repository.save(entity);
        return mapper.toResponse(updated);
    }

    @Override
    public void delete(String id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Notification not found with id: " + id);
        }
        repository.deleteById(id);
    }

    @Override
    public List<NotificationResponse> getAll() {
        return repository.findAll().stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<NotificationResponse> getByTeacherId(Long teacherId) {
        return repository.findByTeacherId(teacherId).stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<NotificationResponse> getByTimetableInfoId(Long timetableInfoId) {
        return repository.findByTimetableInfoId(timetableInfoId).stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<NotificationResponse> getByMajorSectionId(Long majorSectionId) {
        return repository.findByMajorSectionId(majorSectionId).stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<NotificationResponse> getByAction(String action) {
        return repository.findByAction(action).stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
    }
}
