package org.uit.utimea_notification.dto.request;

public record NotificationRequest(
        String action,
        Long teacherId,
        Long timetableInfoId,
        Long majorSectionId
) {}
