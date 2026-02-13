package org.uit.utimea_notification.mapper;

import org.springframework.stereotype.Component;
import org.uit.utimea_notification.dto.request.NotificationRequest;
import org.uit.utimea_notification.dto.response.NotificationResponse;
import org.uit.utimea_notification.entity.Notification;

import java.time.LocalDateTime;

@Component
public class NotificationMapper {

    public Notification toEntity(NotificationRequest request) {
        LocalDateTime now = LocalDateTime.now();
        return Notification.builder()
                .action(request.action())
                .teacherId(request.teacherId())
                .timetableInfoId(request.timetableInfoId())
                .majorSectionId(request.majorSectionId())
                .createdAt(now)
                .updatedAt(now)
                .build();
    }

    public NotificationResponse toResponse(Notification entity) {
        if (entity == null) {
            return null;
        }
        return new NotificationResponse(
                entity.getId(),
                entity.getAction(),
                entity.getTeacherId(),
                entity.getTimetableInfoId(),
                entity.getMajorSectionId(),
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }

    public void updateEntity(Notification entity, NotificationRequest request) {
        entity.setAction(request.action());
        entity.setTeacherId(request.teacherId());
        entity.setTimetableInfoId(request.timetableInfoId());
        entity.setMajorSectionId(request.majorSectionId());
        entity.setUpdatedAt(LocalDateTime.now());
    }
}
