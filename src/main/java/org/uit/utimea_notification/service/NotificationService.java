package org.uit.utimea_notification.service;

import org.uit.utimea_notification.dto.request.NotificationRequest;
import org.uit.utimea_notification.dto.response.NotificationResponse;

import java.util.List;

public interface NotificationService {
    NotificationResponse create(NotificationRequest request);
    NotificationResponse findById(String id);
    NotificationResponse update(String id, NotificationRequest request);
    void delete(String id);
    List<NotificationResponse> getAll();
    List<NotificationResponse> getByTeacherId(Long teacherId);
    List<NotificationResponse> getByTimetableInfoId(Long timetableInfoId);
    List<NotificationResponse> getByMajorSectionId(Long majorSectionId);
    List<NotificationResponse> getByAction(String action);
}
