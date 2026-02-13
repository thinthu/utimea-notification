package org.uit.utimea_notification.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import org.uit.utimea_notification.entity.Notification;

import java.util.List;

@Repository
public interface NotificationRepository extends MongoRepository<Notification, String> {
    List<Notification> findByTeacherId(Long teacherId);
    List<Notification> findByTimetableInfoId(Long timetableInfoId);
    List<Notification> findByMajorSectionId(Long majorSectionId);
    List<Notification> findByAction(String action);
}
