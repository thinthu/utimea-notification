package org.uit.utimea_notification.dto.response;

import java.time.LocalDateTime;

public record NotificationResponse(
        String id,
        String action,
        Long teacherId,
        Long timetableInfoId,
        Long majorSectionId,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {}
