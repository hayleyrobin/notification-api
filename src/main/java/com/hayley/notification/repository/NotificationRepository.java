package com.hayley.notification.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.hayley.notification.entity.Notification;

public interface NotificationRepository extends JpaRepository<Notification, Long> {
    List<Notification> findByType(String type);
    
    // page through only 'SMS' notifications
    Page<Notification> findByType(
        String type,
        Pageable pageable
    );
    
    @Query("""
            SELECT n
            FROM Notification n
            WHERE n.user.id = :userId
            AND n.type = :type
    """)
    List<Notification> findByUserAndType(@Param("userId") Long userId, @Param("type") String type);
}